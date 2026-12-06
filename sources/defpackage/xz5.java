package defpackage;
public final class xz5 extends vz5 {
    public final f06 e;
    public final yz5 f;
    public final si2 h;
    public final Object n;

    public xz5(f06 f06Var, yz5 yz5Var, si2 si2Var, Object obj) {
        this.e = f06Var;
        this.f = yz5Var;
        this.h = si2Var;
        this.n = obj;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        si2 si2Var = this.h;
        si2 E = f06.E(si2Var);
        f06 f06Var = this.e;
        yz5 yz5Var = this.f;
        Object obj = this.n;
        if (E == null || !f06Var.O(yz5Var, E, obj)) {
            yz5Var.a.c(new ub6(2), 2);
            si2 E2 = f06.E(si2Var);
            if (E2 != null && f06Var.O(yz5Var, E2, obj)) {
                return;
            }
            f06Var.f(f06Var.p(yz5Var, obj));
        }
    }
}
