package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class vvb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final kb0 g;

    public vvb(kb0 kb0Var, int i) {
        this.g = kb0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        long j;
        kb0 kb0Var = this.g;
        rac racVar = (rac) kb0Var.e;
        fzb fzbVar = (fzb) kb0Var.f;
        vc4 vc4Var = (vc4) kb0Var.a;
        uac y0 = vc4Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(vc4Var.A());
        }
        int k0 = vc4Var.k0();
        int L = vc4Var.L();
        long k = vc4Var.k();
        if (l != null && k0 == -1) {
            y0.g(l, racVar);
            k -= ovc.n0(racVar.e);
            j = ovc.n0(racVar.d);
        } else if (k0 != -1) {
            j = vc4Var.getDuration();
        } else {
            j = -9223372036854775807L;
        }
        boolean g = vc4Var.g();
        if (g && j != -9223372036854775807L && k >= j) {
            ((dzb) kb0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.e;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                if (elapsedRealtime - this.f >= i) {
                    ((pc4) kb0Var.c).a.w1(new dc4(2, new xvb(3, i), 1003));
                    return;
                }
                return;
            }
            this.e = true;
            this.f = elapsedRealtime;
            this.b = l;
            this.c = k0;
            this.d = L;
            fzbVar.i(3);
            fzbVar.k(3, i);
            return;
        }
        fzbVar.i(3);
        if (g && j != -9223372036854775807L) {
            fzbVar.k(3, (int) Math.ceil(((float) (j - k)) / vc4Var.j().a));
        }
        this.e = false;
    }
}
