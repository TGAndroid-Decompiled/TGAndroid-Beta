package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class xnb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final za0 h;

    public xnb(za0 za0Var, int i) {
        this.h = za0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        za0 za0Var = this.h;
        yqb yqbVar = (yqb) za0Var.f;
        q94 q94Var = (q94) za0Var.a;
        if (!q94Var.k()) {
            if (this.f) {
                yqbVar.g(2);
            }
            this.f = false;
            return;
        }
        h2c y0 = q94Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(q94Var.A());
        }
        int k0 = q94Var.k0();
        int L = q94Var.L();
        long n = q94Var.n();
        if (l != null && k0 == -1) {
            n -= nmc.i0(y0.g(l, (e2c) za0Var.e).e);
        }
        ((wqb) za0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d && n == this.e) {
            if (elapsedRealtime - this.g >= i) {
                ((l94) za0Var.c).a.t1(new c94(2, new aob(2, i), 1003));
                return;
            }
            return;
        }
        this.f = true;
        this.g = elapsedRealtime;
        this.b = l;
        this.c = k0;
        this.d = L;
        this.e = n;
        yqbVar.g(2);
        yqbVar.a.sendEmptyMessageDelayed(2, i);
    }
}
