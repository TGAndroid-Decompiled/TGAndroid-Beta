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
public final class x1d implements zr7 {
    public static final vq3 e = new vq3("wallpaperMaskQueue", true);
    public static final x1d[] f = new x1d[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public x1d(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(w1d w1dVar, l1d l1dVar) {
        jm5 jm5Var = w1dVar.a;
        ArrayList arrayList = w1dVar.d;
        String a = jm5Var.a();
        HashMap hashMap = this.d;
        if (l1dVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((pic) arrayList.get(i)).a(l1dVar);
        }
    }

    public final void c(w1d w1dVar) {
        int i = this.a;
        pe4.H(i);
        File L = pe4.L(w1dVar.e, null, true, true);
        if (L.exists()) {
            e.postRunnable(new kyc(this, w1dVar, L, (byte) 5));
            return;
        }
        String s = pe4.s(null, w1dVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            ds7.f(i).a(this, ds7.Y1);
            ds7.f(i).a(this, ds7.Z1);
        }
        hashMap.put(s, w1dVar);
        pe4 H = pe4.H(i);
        cr5 b = cr5.b(w1dVar.e);
        Object obj = w1dVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        H.X(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, pic picVar) {
        jm5 c = jm5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        String str2 = null;
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            picVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        w1d w1dVar = (w1d) hashMap.get(a);
        if (w1dVar != null) {
            w1dVar.d.add(picVar);
            return;
        }
        w1d w1dVar2 = new w1d(c, str);
        if (z) {
            str2 = str;
        }
        w1dVar2.c = str2;
        w1dVar2.e = document;
        w1dVar2.f = obj;
        w1dVar2.d.add(picVar);
        hashMap.put(a, w1dVar2);
        e.postRunnable(new lvc(this, str, c, w1dVar2, (byte) 6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ds7.Z1;
        int i4 = ds7.Y1;
        if (i == i4 || i == i3) {
            HashMap hashMap = this.c;
            w1d w1dVar = (w1d) hashMap.remove((String) objArr[0]);
            if (w1dVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                ds7.f(i2).n(this, i4);
                ds7.f(i2).n(this, i3);
            }
            if (i == i4) {
                pe4.H(i2);
                e.postRunnable(new kyc(this, w1dVar, pe4.L(w1dVar.e, null, true, true), (byte) 5));
                return;
            }
            e(w1dVar);
        }
    }

    public final void e(w1d w1dVar) {
        String str;
        boolean z = w1dVar.g;
        String str2 = w1dVar.b;
        if (!z && str2.equals(w1dVar.c)) {
            boolean isTestBackend = ConnectionsManager.getInstance(this.a).isTestBackend();
            Context context = a.b;
            if (isTestBackend) {
                str = "wallpaper_patterns_test";
            } else {
                str = "wallpaper_patterns";
            }
            long j = context.getSharedPreferences(str, 0).getLong("rejected_".concat(str2), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                w1dVar.g = true;
                TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str2;
                getwallpaper.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(getwallpaper, new yxa(this, w1dVar, (byte) 27));
                return;
            }
        }
        a(w1dVar, null);
    }
}
