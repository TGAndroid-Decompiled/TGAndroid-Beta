package defpackage;
public final class y78 implements cg6, qd1 {
    public final xf6 a;
    public final ty4 b;
    public z78 c;
    public final a88 d;

    public y78(a88 a88Var, xf6 xf6Var, ty4 ty4Var) {
        ty4Var.getClass();
        this.d = a88Var;
        this.a = xf6Var;
        this.b = ty4Var;
        xf6Var.a(this);
    }

    @Override
    public final void b(fg6 fg6Var, vf6 vf6Var) {
        if (vf6Var == vf6.ON_START) {
            a88 a88Var = this.d;
            ju juVar = a88Var.b;
            ty4 ty4Var = this.b;
            juVar.addLast(ty4Var);
            z78 z78Var = new z78(a88Var, ty4Var);
            ty4Var.b.add(z78Var);
            a88Var.c();
            ty4Var.c = new z43(0, a88Var, a88.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = z78Var;
        } else if (vf6Var == vf6.ON_STOP) {
            z78 z78Var2 = this.c;
            if (z78Var2 != null) {
                z78Var2.cancel();
            }
        } else if (vf6Var == vf6.ON_DESTROY) {
            cancel();
        }
    }

    @Override
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        z78 z78Var = this.c;
        if (z78Var != null) {
            z78Var.cancel();
        }
        this.c = null;
    }
}
