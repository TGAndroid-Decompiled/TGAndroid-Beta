package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class yib {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final aa0 i;

    public yib(aa0 aa0Var, int i) {
        this.i = aa0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        Object obj;
        aa0 aa0Var = this.i;
        amb ambVar = (amb) aa0Var.f;
        y74 y74Var = (y74) aa0Var.a;
        if (y74Var.h() == 2 && y74Var.s() && y74Var.v0() == 0) {
            exb y0 = y74Var.y0();
            if (y0.p()) {
                l = null;
            } else {
                l = y0.l(y74Var.A());
            }
            int k0 = y74Var.k0();
            int L = y74Var.L();
            long b0 = y74Var.b0();
            long max = Math.max(0L, y74Var.o() - Math.max(0L, b0 - y74Var.k()));
            if (l != null && k0 == -1) {
                b0 -= mhc.i0(y0.g(l, (bxb) aa0Var.e).e);
            }
            ((ylb) aa0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.g;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                obj = l;
                if (b0 == this.e && max == this.f) {
                    if (elapsedRealtime - this.h >= i) {
                        ((t74) aa0Var.c).a.t1(new k74(2, new cjb(1, i), 1003));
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
            ambVar.g(1);
            ambVar.a.sendEmptyMessageDelayed(1, i);
            return;
        }
        if (this.g) {
            ambVar.g(1);
        }
        this.g = false;
    }
}
