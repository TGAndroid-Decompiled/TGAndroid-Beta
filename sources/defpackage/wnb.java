package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class wnb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final za0 i;

    public wnb(za0 za0Var, int i) {
        this.i = za0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        Object obj;
        za0 za0Var = this.i;
        yqb yqbVar = (yqb) za0Var.f;
        q94 q94Var = (q94) za0Var.a;
        if (q94Var.h() == 2 && q94Var.s() && q94Var.v0() == 0) {
            h2c y0 = q94Var.y0();
            if (y0.p()) {
                l = null;
            } else {
                l = y0.l(q94Var.A());
            }
            int k0 = q94Var.k0();
            int L = q94Var.L();
            long b0 = q94Var.b0();
            long max = Math.max(0L, q94Var.o() - Math.max(0L, b0 - q94Var.n()));
            if (l != null && k0 == -1) {
                b0 -= nmc.i0(y0.g(l, (e2c) za0Var.e).e);
            }
            ((wqb) za0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.g;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                obj = l;
                if (b0 == this.e && max == this.f) {
                    if (elapsedRealtime - this.h >= i) {
                        ((l94) za0Var.c).a.t1(new c94(2, new aob(1, i), 1003));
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
            yqbVar.g(1);
            yqbVar.a.sendEmptyMessageDelayed(1, i);
            return;
        }
        if (this.g) {
            yqbVar.g(1);
        }
        this.g = false;
    }
}
