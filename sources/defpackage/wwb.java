package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class wwb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final kc0 i;

    public wwb(kc0 kc0Var, int i) {
        this.i = kc0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        Object obj;
        kc0 kc0Var = this.i;
        a0c a0cVar = (a0c) kc0Var.f;
        yd4 yd4Var = (yd4) kc0Var.a;
        if (yd4Var.h() == 2 && yd4Var.s() && yd4Var.v0() == 0) {
            lbc y0 = yd4Var.y0();
            if (y0.p()) {
                l = null;
            } else {
                l = y0.l(yd4Var.A());
            }
            int k0 = yd4Var.k0();
            int L = yd4Var.L();
            long b0 = yd4Var.b0();
            long max = Math.max(0L, yd4Var.o() - Math.max(0L, b0 - yd4Var.k()));
            if (l != null && k0 == -1) {
                b0 -= swc.n0(y0.g(l, (ibc) kc0Var.e).e);
            }
            ((yzb) kc0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.g;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                obj = l;
                if (b0 == this.e && max == this.f) {
                    if (elapsedRealtime - this.h >= i) {
                        ((sd4) kc0Var.c).a.w1(new hd4(2, new axb(1, i), 1003));
                        return;
                    }
                    return;
                }
            } else {
                obj = l;
            }
            this.g = true;
            this.h = elapsedRealtime;
            this.b = obj;
            this.c = k0;
            this.d = L;
            this.e = b0;
            this.f = max;
            a0cVar.i(1);
            a0cVar.k(1, i);
            return;
        }
        if (this.g) {
            a0cVar.i(1);
        }
        this.g = false;
    }
}
