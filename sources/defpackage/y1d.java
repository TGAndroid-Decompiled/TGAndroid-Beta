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
public final class y1d implements as7 {
    public static final wq3 e = new wq3("wallpaperMaskQueue", true);
    public static final y1d[] f = new y1d[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public y1d(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(x1d x1dVar, m1d m1dVar) {
        lm5 lm5Var = x1dVar.a;
        ArrayList arrayList = x1dVar.d;
        String a = lm5Var.a();
        HashMap hashMap = this.d;
        if (m1dVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((qic) arrayList.get(i)).a(m1dVar);
        }
    }

    public final void c(x1d x1dVar) {
        int i = this.a;
        qe4.H(i);
        File L = qe4.L(x1dVar.e, null, true, true);
        if (L.exists()) {
            e.postRunnable(new lyc(this, x1dVar, L, (byte) 5));
            return;
        }
        String s = qe4.s(null, x1dVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            es7.f(i).a(this, es7.Y1);
            es7.f(i).a(this, es7.Z1);
        }
        hashMap.put(s, x1dVar);
        qe4 H = qe4.H(i);
        er5 b = er5.b(x1dVar.e);
        Object obj = x1dVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        H.X(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, qic qicVar) {
        lm5 c = lm5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        String str2 = null;
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            qicVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        x1d x1dVar = (x1d) hashMap.get(a);
        if (x1dVar != null) {
            x1dVar.d.add(qicVar);
            return;
        }
        x1d x1dVar2 = new x1d(c, str);
        if (z) {
            str2 = str;
        }
        x1dVar2.c = str2;
        x1dVar2.e = document;
        x1dVar2.f = obj;
        x1dVar2.d.add(qicVar);
        hashMap.put(a, x1dVar2);
        e.postRunnable(new mvc(this, str, c, x1dVar2, (byte) 6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.Z1;
        int i4 = es7.Y1;
        if (i == i4 || i == i3) {
            HashMap hashMap = this.c;
            x1d x1dVar = (x1d) hashMap.remove((String) objArr[0]);
            if (x1dVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                es7.f(i2).n(this, i4);
                es7.f(i2).n(this, i3);
            }
            if (i == i4) {
                qe4.H(i2);
                e.postRunnable(new lyc(this, x1dVar, qe4.L(x1dVar.e, null, true, true), (byte) 5));
                return;
            }
            e(x1dVar);
        }
    }

    public final void e(x1d x1dVar) {
        String str;
        boolean z = x1dVar.g;
        String str2 = x1dVar.b;
        if (!z && str2.equals(x1dVar.c)) {
            boolean isTestBackend = ConnectionsManager.getInstance(this.a).isTestBackend();
            Context context = a.b;
            if (isTestBackend) {
                str = "wallpaper_patterns_test";
            } else {
                str = "wallpaper_patterns";
            }
            long j = context.getSharedPreferences(str, 0).getLong("rejected_".concat(str2), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                x1dVar.g = true;
                TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str2;
                getwallpaper.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(getwallpaper, new zxa(this, x1dVar, (byte) 27));
                return;
            }
        }
        a(x1dVar, null);
    }
}
