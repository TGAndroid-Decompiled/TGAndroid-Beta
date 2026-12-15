package defpackage;
public final class x16 extends v16 {
    public final f26 e;
    public final y16 f;
    public final ij2 h;
    public final Object n;

    public x16(f26 f26Var, y16 y16Var, ij2 ij2Var, Object obj) {
        this.e = f26Var;
        this.f = y16Var;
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
        ij2 E = f26.E(ij2Var);
        f26 f26Var = this.e;
        y16 y16Var = this.f;
        Object obj = this.n;
        if (E == null || !f26Var.O(y16Var, E, obj)) {
            y16Var.a.c(new wd6(2), 2);
            ij2 E2 = f26.E(ij2Var);
            if (E2 != null && f26Var.O(y16Var, E2, obj)) {
                return;
            }
            f26Var.f(f26Var.p(y16Var, obj));
        }
    }
}
