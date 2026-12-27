package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
public final class yg3 {
    public final st5 a;
    public final HashMap b;
    public final boolean c;
    public final zg3 d;

    public yg3(zg3 zg3Var, st5 st5Var, boolean z) {
        this.d = zg3Var;
        this.a = st5Var;
        HashMap hashMap = new HashMap();
        jee n = st5Var.a().n();
        while (n.hasNext()) {
            String str = (String) n.next();
            Uri uri = (Uri) st5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new xg3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        i4h.q(hashMap.containsKey(uri));
        xg3 xg3Var = (xg3) hashMap.get(uri);
        xg3Var.getClass();
        xg3Var.r = SystemClock.elapsedRealtime() + j;
        zg3 zg3Var = this.d;
        ws5 ws5Var = zg3Var.y;
        if (((ws5Var == null || !ws5Var.k || str != null) && f(str, false)) || ((uri2 = zg3Var.L) != null && !uri.equals(uri2))) {
            return true;
        }
        t06 t06Var = zg3Var.H;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < t06Var.size(); i++) {
            Uri b = ((st5) t06Var.get(i)).b();
            yg3 yg3Var = (yg3) zg3Var.d.get(b);
            yg3Var.getClass();
            if (!yg3Var.c(elapsedRealtime, b)) {
                zg3Var.L = b;
                yg3Var.d(b, zg3Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final ht5 b(Uri uri) {
        HashMap hashMap = this.b;
        i4h.q(hashMap.containsKey(uri));
        xg3 xg3Var = (xg3) hashMap.get(uri);
        xg3Var.getClass();
        return xg3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        i4h.q(hashMap.containsKey(uri));
        xg3 xg3Var = (xg3) hashMap.get(uri);
        xg3Var.getClass();
        if (j <= xg3Var.r) {
            return true;
        }
        return false;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        i4h.q(hashMap.containsKey(uri));
        xg3 xg3Var = (xg3) hashMap.get(uri);
        xg3Var.getClass();
        xg3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        Uri uri2;
        HashMap hashMap = this.b;
        i4h.q(hashMap.containsKey(uri));
        xg3 xg3Var = (xg3) hashMap.get(uri);
        xg3Var.getClass();
        if (z) {
            uri2 = xg3Var.a();
        } else {
            uri2 = xg3Var.a;
        }
        xg3Var.c(uri2);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        st5 st5Var = this.a;
        HashMap hashMap = this.b;
        if (str != null) {
            for (xg3 xg3Var : hashMap.values()) {
                if (xg3Var.b.contains(str)) {
                    xg3Var.r = 0L;
                }
            }
        } else {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (it.hasNext()) {
                    xg3 xg3Var2 = (xg3) it.next();
                    if (!xg3Var2.b.contains(st5Var.d) && elapsedRealtime > xg3Var2.r) {
                        str = (String) xg3Var2.b.iterator().next();
                        break;
                    }
                } else {
                    str = null;
                    break;
                }
            }
        }
        if (str == null) {
            return false;
        }
        Uri b = st5Var.b();
        i4h.q(st5Var.b.containsKey(str));
        st5Var.d = str;
        Uri b2 = st5Var.b();
        zg3 zg3Var = this.d;
        if (b.equals(zg3Var.L)) {
            zg3Var.h(b2, z);
        }
        xg3 xg3Var3 = (xg3) hashMap.get(b);
        xg3Var3.getClass();
        xg3 xg3Var4 = (xg3) hashMap.get(b2);
        xg3Var4.getClass();
        xg3Var4.x = xg3Var3.x;
        xg3Var3.x = false;
        return true;
    }
}
