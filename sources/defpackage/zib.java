package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class zib {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final aa0 h;

    public zib(aa0 aa0Var, int i) {
        this.h = aa0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        aa0 aa0Var = this.h;
        amb ambVar = (amb) aa0Var.f;
        y74 y74Var = (y74) aa0Var.a;
        if (!y74Var.g()) {
            if (this.f) {
                ambVar.g(2);
            }
            this.f = false;
            return;
        }
        exb y0 = y74Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(y74Var.A());
        }
        int k0 = y74Var.k0();
        int L = y74Var.L();
        long k = y74Var.k();
        if (l != null && k0 == -1) {
            k -= mhc.i0(y0.g(l, (bxb) aa0Var.e).e);
        }
        ((ylb) aa0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d && k == this.e) {
            if (elapsedRealtime - this.g >= i) {
                ((t74) aa0Var.c).a.t1(new k74(2, new cjb(2, i), 1003));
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
        ambVar.g(2);
        ambVar.a.sendEmptyMessageDelayed(2, i);
    }
}
