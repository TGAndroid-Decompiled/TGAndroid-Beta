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
public final class y0d implements gr7 {
    public static final aq3 e = new aq3("wallpaperMaskQueue", true);
    public static final y0d[] f = new y0d[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public y0d(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(x0d x0dVar, n0d n0dVar) {
        pl5 pl5Var = x0dVar.a;
        ArrayList arrayList = x0dVar.d;
        String a = pl5Var.a();
        HashMap hashMap = this.d;
        if (n0dVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((phc) arrayList.get(i)).a(n0dVar);
        }
    }

    public final void c(x0d x0dVar) {
        int i = this.a;
        ud4.H(i);
        File L = ud4.L(x0dVar.e, null, true, true);
        if (L.exists()) {
            e.postRunnable(new mxc(this, x0dVar, L, (byte) 4));
            return;
        }
        String s = ud4.s(null, x0dVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            kr7.f(i).a(this, kr7.Y1);
            kr7.f(i).a(this, kr7.Z1);
        }
        hashMap.put(s, x0dVar);
        ud4 H = ud4.H(i);
        iq5 b = iq5.b(x0dVar.e);
        Object obj = x0dVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        H.X(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, phc phcVar) {
        pl5 c = pl5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        String str2 = null;
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            phcVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        x0d x0dVar = (x0d) hashMap.get(a);
        if (x0dVar != null) {
            x0dVar.d.add(phcVar);
            return;
        }
        x0d x0dVar2 = new x0d(c, str);
        if (z) {
            str2 = str;
        }
        x0dVar2.c = str2;
        x0dVar2.e = document;
        x0dVar2.f = obj;
        x0dVar2.d.add(phcVar);
        hashMap.put(a, x0dVar2);
        e.postRunnable(new muc(this, str, c, x0dVar2, (byte) 6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = kr7.Z1;
        int i4 = kr7.Y1;
        if (i == i4 || i == i3) {
            HashMap hashMap = this.c;
            x0d x0dVar = (x0d) hashMap.remove((String) objArr[0]);
            if (x0dVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                kr7.f(i2).n(this, i4);
                kr7.f(i2).n(this, i3);
            }
            if (i == i4) {
                ud4.H(i2);
                e.postRunnable(new mxc(this, x0dVar, ud4.L(x0dVar.e, null, true, true), (byte) 4));
                return;
            }
            e(x0dVar);
        }
    }

    public final void e(x0d x0dVar) {
        String str;
        boolean z = x0dVar.g;
        String str2 = x0dVar.b;
        if (!z && str2.equals(x0dVar.c)) {
            boolean isTestBackend = ConnectionsManager.getInstance(this.a).isTestBackend();
            Context context = a.b;
            if (isTestBackend) {
                str = "wallpaper_patterns_test";
            } else {
                str = "wallpaper_patterns";
            }
            long j = context.getSharedPreferences(str, 0).getLong("rejected_".concat(str2), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                x0dVar.g = true;
                TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str2;
                getwallpaper.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(getwallpaper, new cxa(this, x0dVar, (byte) 27));
                return;
            }
        }
        a(x0dVar, null);
    }
}
