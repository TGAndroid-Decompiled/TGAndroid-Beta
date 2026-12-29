package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class znb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final sb0 i;

    public znb(sb0 sb0Var, int i) {
        this.i = sb0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        Object obj;
        sb0 sb0Var = this.i;
        krb krbVar = (krb) sb0Var.f;
        fa4 fa4Var = (fa4) sb0Var.a;
        if (fa4Var.h() == 2 && fa4Var.s() && fa4Var.v0() == 0) {
            dqe y0 = fa4Var.y0();
            if (y0.p()) {
                l = null;
            } else {
                l = y0.l(fa4Var.A());
            }
            int k0 = fa4Var.k0();
            int L = fa4Var.L();
            long b0 = fa4Var.b0();
            long max = Math.max(0L, fa4Var.o() - Math.max(0L, b0 - fa4Var.k()));
            if (l != null && k0 == -1) {
                b0 -= lbf.n0(y0.g(l, (aqe) sb0Var.e).e);
            }
            ((irb) sb0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.g;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                obj = l;
                if (b0 == this.e && max == this.f) {
                    if (elapsedRealtime - this.h >= i) {
                        ((z94) sb0Var.c).a.w1(new o94(2, new dob(1, i), 1003));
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
            krbVar.i(1);
            krbVar.k(1, i);
            return;
        }
        if (this.g) {
            krbVar.i(1);
        }
        this.g = false;
    }
}
