package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
public final class wg3 implements qt5 {
    public final zg3 a;

    public wg3(zg3 zg3Var) {
        this.a = zg3Var;
    }

    @Override
    public final void a() {
        this.a.e.remove(this);
    }

    @Override
    public final boolean b(Uri uri, re reVar, boolean z) {
        boolean z2;
        boolean f;
        zg3 zg3Var = this.a;
        HashMap hashMap = zg3Var.d;
        if (zg3Var.M == null) {
            ws5 ws5Var = zg3Var.y;
            if (ws5Var != null && ws5Var.k) {
                z2 = true;
            } else {
                z2 = false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            yg3 yg3Var = (yg3) hashMap.get(uri);
            yg3Var.getClass();
            st5 st5Var = yg3Var.a;
            int size = st5Var.b.size();
            jee n = f16.q(st5Var.b.values()).n();
            int i = 0;
            while (n.hasNext()) {
                if (zg3Var.e(elapsedRealtime, (Uri) n.next())) {
                    i++;
                }
            }
            int size2 = zg3Var.H.size();
            vv4 listIterator = zg3Var.H.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                st5 st5Var2 = (st5) listIterator.next();
                if (z2) {
                    f = zg3Var.e(elapsedRealtime, st5Var2.b());
                } else {
                    f = zg3Var.f(st5Var2, elapsedRealtime);
                }
                if (f) {
                    i2++;
                }
            }
            hn6 hn6Var = new hn6(z2, size, i, size2, i2);
            zg3Var.c.getClass();
            in6 d = yhg.d(hn6Var, reVar);
            if (d != null) {
                long j = d.b;
                if (z2 && d.a == 1) {
                    ws5 ws5Var2 = zg3Var.y;
                    ws5Var2.getClass();
                    return ws5Var2.a(j);
                }
                yg3 yg3Var2 = (yg3) hashMap.get(uri);
                if (yg3Var2 != null) {
                    return yg3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
