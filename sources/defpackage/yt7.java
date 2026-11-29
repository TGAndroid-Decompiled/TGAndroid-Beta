package defpackage;
public final class yt7 implements c56, ub1 {
    public final x46 a;
    public final er4 b;
    public zt7 c;
    public final au7 d;

    public yt7(au7 au7Var, x46 x46Var, er4 er4Var) {
        er4Var.getClass();
        this.d = au7Var;
        this.a = x46Var;
        this.b = er4Var;
        x46Var.a(this);
    }

    @Override
    public final void b(f56 f56Var, v46 v46Var) {
        if (v46Var == v46.ON_START) {
            au7 au7Var = this.d;
            lt ltVar = au7Var.b;
            er4 er4Var = this.b;
            ltVar.addLast(er4Var);
            zt7 zt7Var = new zt7(au7Var, er4Var);
            er4Var.b.add(zt7Var);
            au7Var.c();
            er4Var.c = new o13(0, au7Var, au7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = zt7Var;
        } else if (v46Var == v46.ON_STOP) {
            zt7 zt7Var2 = this.c;
            if (zt7Var2 != null) {
                zt7Var2.cancel();
            }
        } else if (v46Var == v46.ON_DESTROY) {
            cancel();
        }
    }

    @Override
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        zt7 zt7Var = this.c;
        if (zt7Var != null) {
            zt7Var.cancel();
        }
        this.c = null;
    }
}
