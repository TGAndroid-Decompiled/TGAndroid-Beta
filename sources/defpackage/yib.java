package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class yib {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final aa0 h;

    public yib(aa0 aa0Var, int i) {
        this.h = aa0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        aa0 aa0Var = this.h;
        zlb zlbVar = (zlb) aa0Var.f;
        z74 z74Var = (z74) aa0Var.a;
        if (!z74Var.g()) {
            if (this.f) {
                zlbVar.g(2);
            }
            this.f = false;
            return;
        }
        cxb y0 = z74Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(z74Var.A());
        }
        int k0 = z74Var.k0();
        int L = z74Var.L();
        long k = z74Var.k();
        if (l != null && k0 == -1) {
            k -= jhc.i0(y0.g(l, (zwb) aa0Var.e).e);
        }
        ((xlb) aa0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d && k == this.e) {
            if (elapsedRealtime - this.g >= i) {
                ((u74) aa0Var.c).a.t1(new l74(2, new bjb(2, i), 1003));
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
        zlbVar.g(2);
        zlbVar.a.sendEmptyMessageDelayed(2, i);
    }
}
