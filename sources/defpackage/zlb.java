package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class zlb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final sb0 i;

    public zlb(sb0 sb0Var, int i) {
        this.i = sb0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        Object obj;
        sb0 sb0Var = this.i;
        cpb cpbVar = (cpb) sb0Var.f;
        ea4 ea4Var = (ea4) sb0Var.a;
        if (ea4Var.h() == 2 && ea4Var.s() && ea4Var.v0() == 0) {
            cne y0 = ea4Var.y0();
            if (y0.p()) {
                l = null;
            } else {
                l = y0.l(ea4Var.A());
            }
            int k0 = ea4Var.k0();
            int L = ea4Var.L();
            long b0 = ea4Var.b0();
            long max = Math.max(0L, ea4Var.o() - Math.max(0L, b0 - ea4Var.k()));
            if (l != null && k0 == -1) {
                b0 -= t7f.n0(y0.g(l, (zme) sb0Var.e).e);
            }
            ((apb) sb0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.g;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                obj = l;
                if (b0 == this.e && max == this.f) {
                    if (elapsedRealtime - this.h >= i) {
                        ((y94) sb0Var.c).a.w1(new n94(2, new dmb(1, i), 1003));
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
            cpbVar.i(1);
            cpbVar.k(1, i);
            return;
        }
        if (this.g) {
            cpbVar.i(1);
        }
        this.g = false;
    }
}
