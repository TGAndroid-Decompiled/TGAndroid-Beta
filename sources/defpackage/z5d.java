package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class z5d implements kv7 {
    public static final rr3 e = new rr3("wallpaperMaskQueue", true);
    public static final z5d[] f = new z5d[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public z5d(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(y5d y5dVar, n5d n5dVar) {
        wo5 wo5Var = y5dVar.a;
        ArrayList arrayList = y5dVar.d;
        String a = wo5Var.a();
        HashMap hashMap = this.d;
        if (n5dVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((qmc) arrayList.get(i)).a(n5dVar);
        }
    }

    public final void c(y5d y5dVar) {
        int i = this.a;
        uf4.H(i);
        File L = uf4.L(y5dVar.e, null, true, true);
        if (L.exists()) {
            e.postRunnable(new szc(this, y5dVar, L, (byte) 10));
            return;
        }
        String s = uf4.s(null, y5dVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            ov7.f(i).a(this, ov7.a2);
            ov7.f(i).a(this, ov7.b2);
        }
        hashMap.put(s, y5dVar);
        uf4 H = uf4.H(i);
        qt5 b = qt5.b(y5dVar.e);
        Object obj = y5dVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        H.X(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, qmc qmcVar) {
        wo5 c = wo5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        String str2 = null;
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            qmcVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        y5d y5dVar = (y5d) hashMap.get(a);
        if (y5dVar != null) {
            y5dVar.d.add(qmcVar);
            return;
        }
        y5d y5dVar2 = new y5d(c, str);
        if (z) {
            str2 = str;
        }
        y5dVar2.c = str2;
        y5dVar2.e = document;
        y5dVar2.f = obj;
        y5dVar2.d.add(qmcVar);
        hashMap.put(a, y5dVar2);
        e.postRunnable(new mzc(this, str, c, y5dVar2, (byte) 6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ov7.b2;
        int i4 = ov7.a2;
        if (i == i4 || i == i3) {
            HashMap hashMap = this.c;
            y5d y5dVar = (y5d) hashMap.remove((String) objArr[0]);
            if (y5dVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                ov7.f(i2).n(this, i4);
                ov7.f(i2).n(this, i3);
            }
            if (i == i4) {
                uf4.H(i2);
                e.postRunnable(new szc(this, y5dVar, uf4.L(y5dVar.e, null, true, true), (byte) 10));
                return;
            }
            e(y5dVar);
        }
    }

    public final void e(y5d y5dVar) {
        String str;
        boolean z = y5dVar.g;
        String str2 = y5dVar.b;
        if (!z && str2.equals(y5dVar.c)) {
            boolean isTestBackend = ConnectionsManager.getInstance(this.a).isTestBackend();
            Context context = a.b;
            if (isTestBackend) {
                str = "wallpaper_patterns_test";
            } else {
                str = "wallpaper_patterns";
            }
            long j = context.getSharedPreferences(str, 0).getLong("rejected_".concat(str2), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                y5dVar.g = true;
                TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str2;
                getwallpaper.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(getwallpaper, new q2b(this, y5dVar, (byte) 26));
                return;
            }
        }
        a(y5dVar, null);
    }
}
