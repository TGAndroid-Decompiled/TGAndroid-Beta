package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class ywb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final kc0 g;

    public ywb(kc0 kc0Var, int i) {
        this.g = kc0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        long j;
        kc0 kc0Var = this.g;
        ibc ibcVar = (ibc) kc0Var.e;
        a0c a0cVar = (a0c) kc0Var.f;
        yd4 yd4Var = (yd4) kc0Var.a;
        lbc y0 = yd4Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(yd4Var.A());
        }
        int k0 = yd4Var.k0();
        int L = yd4Var.L();
        long k = yd4Var.k();
        if (l != null && k0 == -1) {
            y0.g(l, ibcVar);
            k -= swc.n0(ibcVar.e);
            j = swc.n0(ibcVar.d);
        } else if (k0 != -1) {
            j = yd4Var.getDuration();
        } else {
            j = -9223372036854775807L;
        }
        boolean g = yd4Var.g();
        if (g && j != -9223372036854775807L && k >= j) {
            ((yzb) kc0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.e;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                if (elapsedRealtime - this.f >= i) {
                    ((sd4) kc0Var.c).a.w1(new hd4(2, new axb(3, i), 1003));
                    return;
                }
                return;
            }
            this.e = true;
            this.f = elapsedRealtime;
            this.b = l;
            this.c = k0;
            this.d = L;
            a0cVar.i(3);
            a0cVar.k(3, i);
            return;
        }
        a0cVar.i(3);
        if (g && j != -9223372036854775807L) {
            a0cVar.k(3, (int) Math.ceil(((float) (j - k)) / yd4Var.j().a));
        }
        this.e = false;
    }
}
