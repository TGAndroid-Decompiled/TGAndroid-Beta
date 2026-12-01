package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class wib {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final aa0 g;

    public wib(aa0 aa0Var, int i) {
        this.g = aa0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        long j;
        aa0 aa0Var = this.g;
        wwb wwbVar = (wwb) aa0Var.e;
        wlb wlbVar = (wlb) aa0Var.f;
        y74 y74Var = (y74) aa0Var.a;
        zwb y0 = y74Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(y74Var.A());
        }
        int k0 = y74Var.k0();
        int L = y74Var.L();
        long k = y74Var.k();
        if (l != null && k0 == -1) {
            y0.g(l, wwbVar);
            k -= ghc.i0(wwbVar.e);
            j = ghc.i0(wwbVar.d);
        } else if (k0 != -1) {
            j = y74Var.getDuration();
        } else {
            j = -9223372036854775807L;
        }
        boolean g = y74Var.g();
        if (g && j != -9223372036854775807L && k >= j) {
            ((ulb) aa0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.e;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                if (elapsedRealtime - this.f >= i) {
                    ((t74) aa0Var.c).a.t1(new k74(2, new yib(3, i), 1003));
                    return;
                }
                return;
            }
            this.e = true;
            this.f = elapsedRealtime;
            this.b = l;
            this.c = k0;
            this.d = L;
            wlbVar.g(3);
            wlbVar.a.sendEmptyMessageDelayed(3, i);
            return;
        }
        wlbVar.g(3);
        if (g && j != -9223372036854775807L) {
            wlbVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil(((float) (j - k)) / y74Var.i().a));
        }
        this.e = false;
    }
}
