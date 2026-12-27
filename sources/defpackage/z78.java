package defpackage;
public final class z78 implements qd1 {
    public final ty4 a;
    public final a88 b;

    public z78(a88 a88Var, ty4 ty4Var) {
        this.b = a88Var;
        this.a = ty4Var;
    }

    @Override
    public final void cancel() {
        a88 a88Var = this.b;
        ju juVar = a88Var.b;
        ty4 ty4Var = this.a;
        juVar.remove(ty4Var);
        if (i46.a(a88Var.c, ty4Var)) {
            ty4Var.a();
            a88Var.c = null;
        }
        ty4Var.b.remove(this);
        u05 u05Var = ty4Var.c;
        if (u05Var != null) {
            u05Var.invoke();
        }
        ty4Var.c = null;
    }
}
