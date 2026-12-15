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
    public final za0 i;

    public znb(za0 za0Var, int i) {
        this.i = za0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        Object obj;
        za0 za0Var = this.i;
        crb crbVar = (crb) za0Var.f;
        r94 r94Var = (r94) za0Var.a;
        if (r94Var.h() == 2 && r94Var.s() && r94Var.v0() == 0) {
            j2c y0 = r94Var.y0();
            if (y0.p()) {
                l = null;
            } else {
                l = y0.l(r94Var.A());
            }
            int k0 = r94Var.k0();
            int L = r94Var.L();
            long b0 = r94Var.b0();
            long max = Math.max(0L, r94Var.o() - Math.max(0L, b0 - r94Var.n()));
            if (l != null && k0 == -1) {
                b0 -= pmc.i0(y0.g(l, (g2c) za0Var.e).e);
            }
            ((arb) za0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.g;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                obj = l;
                if (b0 == this.e && max == this.f) {
                    if (elapsedRealtime - this.h >= i) {
                        ((m94) za0Var.c).a.t1(new d94(2, new dob(1, i), 1003));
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
            crbVar.g(1);
            crbVar.a.sendEmptyMessageDelayed(1, i);
            return;
        }
        if (this.g) {
            crbVar.g(1);
        }
        this.g = false;
    }
}
