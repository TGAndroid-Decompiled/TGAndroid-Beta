package defpackage;
public final class y16 extends w16 {
    public final g26 e;
    public final z16 f;
    public final ij2 h;
    public final Object n;

    public y16(g26 g26Var, z16 z16Var, ij2 ij2Var, Object obj) {
        this.e = g26Var;
        this.f = z16Var;
        this.h = ij2Var;
        this.n = obj;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        ij2 ij2Var = this.h;
        ij2 E = g26.E(ij2Var);
        g26 g26Var = this.e;
        z16 z16Var = this.f;
        Object obj = this.n;
        if (E == null || !g26Var.O(z16Var, E, obj)) {
            z16Var.a.c(new xd6(2), 2);
            ij2 E2 = g26.E(ij2Var);
            if (E2 != null && g26Var.O(z16Var, E2, obj)) {
                return;
            }
            g26Var.f(g26Var.p(z16Var, obj));
        }
    }
}
