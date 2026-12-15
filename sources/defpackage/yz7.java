package defpackage;
public final class yz7 implements s96, gc1 {
    public final n96 a;
    public final xt4 b;
    public zz7 c;
    public final a08 d;

    public yz7(a08 a08Var, n96 n96Var, xt4 xt4Var) {
        xt4Var.getClass();
        this.d = a08Var;
        this.a = n96Var;
        this.b = xt4Var;
        n96Var.a(this);
    }

    @Override
    public final void b(v96 v96Var, l96 l96Var) {
        if (l96Var == l96.ON_START) {
            a08 a08Var = this.d;
            kt ktVar = a08Var.b;
            xt4 xt4Var = this.b;
            ktVar.addLast(xt4Var);
            zz7 zz7Var = new zz7(a08Var, xt4Var);
            xt4Var.b.add(zz7Var);
            a08Var.c();
            xt4Var.c = new z23(0, a08Var, a08.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = zz7Var;
        } else if (l96Var == l96.ON_STOP) {
            zz7 zz7Var2 = this.c;
            if (zz7Var2 != null) {
                zz7Var2.cancel();
            }
        } else if (l96Var == l96.ON_DESTROY) {
            cancel();
        }
    }

    @Override
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        zz7 zz7Var = this.c;
        if (zz7Var != null) {
            zz7Var.cancel();
        }
        this.c = null;
    }
}
