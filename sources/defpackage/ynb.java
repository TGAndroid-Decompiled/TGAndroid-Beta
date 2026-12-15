package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class ynb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final za0 g;

    public ynb(za0 za0Var, int i) {
        this.g = za0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        long j;
        za0 za0Var = this.g;
        e2c e2cVar = (e2c) za0Var.e;
        yqb yqbVar = (yqb) za0Var.f;
        q94 q94Var = (q94) za0Var.a;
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
            y0.g(l, e2cVar);
            n -= nmc.i0(e2cVar.e);
            j = nmc.i0(e2cVar.d);
        } else if (k0 != -1) {
            j = q94Var.getDuration();
        } else {
            j = -9223372036854775807L;
        }
        boolean k = q94Var.k();
        if (k && j != -9223372036854775807L && n >= j) {
            ((wqb) za0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.e;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                if (elapsedRealtime - this.f >= i) {
                    ((l94) za0Var.c).a.t1(new c94(2, new aob(3, i), 1003));
                    return;
                }
                return;
            }
            this.e = true;
            this.f = elapsedRealtime;
            this.b = l;
            this.c = k0;
            this.d = L;
            yqbVar.g(3);
            yqbVar.a.sendEmptyMessageDelayed(3, i);
            return;
        }
        yqbVar.g(3);
        if (k && j != -9223372036854775807L) {
            yqbVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil(((float) (j - n)) / q94Var.e().a));
        }
        this.e = false;
    }
}
