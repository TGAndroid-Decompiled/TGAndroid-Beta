package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class wgb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final qa0 h;

    public wgb(qa0 qa0Var, int i) {
        this.h = qa0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        qa0 qa0Var = this.h;
        xjb xjbVar = (xjb) qa0Var.f;
        v74 v74Var = (v74) qa0Var.a;
        if (!v74Var.i()) {
            if (this.f) {
                xjbVar.g(2);
            }
            this.f = false;
            return;
        }
        cvb y0 = v74Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(v74Var.A());
        }
        int k0 = v74Var.k0();
        int L = v74Var.L();
        long k = v74Var.k();
        if (l != null && k0 == -1) {
            k -= ifc.i0(y0.g(l, (zub) qa0Var.e).e);
        }
        ((vjb) qa0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d && k == this.e) {
            if (elapsedRealtime - this.g >= i) {
                ((q74) qa0Var.c).a.t1(new i74(2, new zgb(2, i), 1003));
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
        xjbVar.g(2);
        xjbVar.a.sendEmptyMessageDelayed(2, i);
    }
}
