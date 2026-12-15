package defpackage;
public final class zz7 implements gc1 {
    public final xt4 a;
    public final a08 b;

    public zz7(a08 a08Var, xt4 xt4Var) {
        this.b = a08Var;
        this.a = xt4Var;
    }

    @Override
    public final void cancel() {
        a08 a08Var = this.b;
        kt ktVar = a08Var.b;
        xt4 xt4Var = this.a;
        ktVar.remove(xt4Var);
        if (by5.a(a08Var.c, xt4Var)) {
            xt4Var.a();
            a08Var.c = null;
        }
        xt4Var.b.remove(this);
        ov4 ov4Var = xt4Var.c;
        if (ov4Var != null) {
            ov4Var.invoke();
        }
        xt4Var.c = null;
    }
}
