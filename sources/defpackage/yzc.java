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
public final class yzc implements hq7 {
    public static final hp3 e = new hp3("wallpaperMaskQueue", true);
    public static final yzc[] f = new yzc[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public yzc(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(xzc xzcVar, nzc nzcVar) {
        sk5 sk5Var = xzcVar.a;
        ArrayList arrayList = xzcVar.d;
        String a = sk5Var.a();
        HashMap hashMap = this.d;
        if (nzcVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ngc) arrayList.get(i)).a(nzcVar);
        }
    }

    public final void c(xzc xzcVar) {
        int i = this.a;
        zc4.H(i);
        File K = zc4.K(xzcVar.e, null, true, true);
        if (K.exists()) {
            e.postRunnable(new kwc(this, xzcVar, K, (byte) 5));
            return;
        }
        String s = zc4.s(null, xzcVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            lq7.f(i).a(this, lq7.Y1);
            lq7.f(i).a(this, lq7.Z1);
        }
        hashMap.put(s, xzcVar);
        zc4 H = zc4.H(i);
        mp5 b = mp5.b(xzcVar.e);
        Object obj = xzcVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        H.W(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, ngc ngcVar) {
        sk5 c = sk5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        String str2 = null;
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            ngcVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        xzc xzcVar = (xzc) hashMap.get(a);
        if (xzcVar != null) {
            xzcVar.d.add(ngcVar);
            return;
        }
        xzc xzcVar2 = new xzc(c, str);
        if (z) {
            str2 = str;
        }
        xzcVar2.c = str2;
        xzcVar2.e = document;
        xzcVar2.f = obj;
        xzcVar2.d.add(ngcVar);
        hashMap.put(a, xzcVar2);
        e.postRunnable(new mtc(this, str, c, xzcVar2, (byte) 6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.Z1;
        int i4 = lq7.Y1;
        if (i == i4 || i == i3) {
            HashMap hashMap = this.c;
            xzc xzcVar = (xzc) hashMap.remove((String) objArr[0]);
            if (xzcVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                lq7.f(i2).n(this, i4);
                lq7.f(i2).n(this, i3);
            }
            if (i == i4) {
                zc4.H(i2);
                e.postRunnable(new kwc(this, xzcVar, zc4.K(xzcVar.e, null, true, true), (byte) 5));
                return;
            }
            e(xzcVar);
        }
    }

    public final void e(xzc xzcVar) {
        String str;
        boolean z = xzcVar.g;
        String str2 = xzcVar.b;
        if (!z && str2.equals(xzcVar.c)) {
            boolean isTestBackend = ConnectionsManager.getInstance(this.a).isTestBackend();
            Context context = a.b;
            if (isTestBackend) {
                str = "wallpaper_patterns_test";
            } else {
                str = "wallpaper_patterns";
            }
            long j = context.getSharedPreferences(str, 0).getLong("rejected_".concat(str2), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                xzcVar.g = true;
                TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str2;
                getwallpaper.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(getwallpaper, new bwa(this, xzcVar, (byte) 27));
                return;
            }
        }
        a(xzcVar, null);
    }
}
