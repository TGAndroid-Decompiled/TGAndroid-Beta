package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class vxb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final kc0 h;

    public vxb(kc0 kc0Var, int i) {
        this.h = kc0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        kc0 kc0Var = this.h;
        h1c h1cVar = (h1c) kc0Var.f;
        ae4 ae4Var = (ae4) kc0Var.a;
        if (!ae4Var.g()) {
            if (this.f) {
                h1cVar.i(2);
            }
            this.f = false;
            return;
        }
        wcc y0 = ae4Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(ae4Var.A());
        }
        int k0 = ae4Var.k0();
        int L = ae4Var.L();
        long k = ae4Var.k();
        if (l != null && k0 == -1) {
            k -= ayc.n0(y0.g(l, (tcc) kc0Var.e).e);
        }
        ((f1c) kc0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d && k == this.e) {
            if (elapsedRealtime - this.g >= i) {
                ((ud4) kc0Var.c).a.w1(new jd4(2, new yxb(2, i), 1003));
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
        h1cVar.i(2);
        h1cVar.k(2, i);
    }
}
