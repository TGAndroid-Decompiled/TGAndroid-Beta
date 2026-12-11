package defpackage;
public final class z06 extends x06 {
    public final h16 e;
    public final a16 f;
    public final wi2 h;
    public final Object n;

    public z06(h16 h16Var, a16 a16Var, wi2 wi2Var, Object obj) {
        this.e = h16Var;
        this.f = a16Var;
        this.h = wi2Var;
        this.n = obj;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        wi2 wi2Var = this.h;
        wi2 E = h16.E(wi2Var);
        h16 h16Var = this.e;
        a16 a16Var = this.f;
        Object obj = this.n;
        if (E == null || !h16Var.O(a16Var, E, obj)) {
            a16Var.a.c(new yc6(2), 2);
            wi2 E2 = h16.E(wi2Var);
            if (E2 != null && h16Var.O(a16Var, E2, obj)) {
                return;
            }
            h16Var.f(h16Var.p(a16Var, obj));
        }
    }
}
