package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class xwb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final kc0 h;

    public xwb(kc0 kc0Var, int i) {
        this.h = kc0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        kc0 kc0Var = this.h;
        a0c a0cVar = (a0c) kc0Var.f;
        yd4 yd4Var = (yd4) kc0Var.a;
        if (!yd4Var.g()) {
            if (this.f) {
                a0cVar.i(2);
            }
            this.f = false;
            return;
        }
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
            k -= swc.n0(y0.g(l, (ibc) kc0Var.e).e);
        }
        ((yzb) kc0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d && k == this.e) {
            if (elapsedRealtime - this.g >= i) {
                ((sd4) kc0Var.c).a.w1(new hd4(2, new axb(2, i), 1003));
                return;
            }
            return;
        }
        this.f = true;
        this.g = elapsedRealtime;
        this.b = l;
        this.c = k0;
        this.d = L;
        this.e = k;
        a0cVar.i(2);
        a0cVar.k(2, i);
    }
}
