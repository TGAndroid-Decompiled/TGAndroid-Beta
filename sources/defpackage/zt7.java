package defpackage;
public final class zt7 implements ub1 {
    public final er4 a;
    public final au7 b;

    public zt7(au7 au7Var, er4 er4Var) {
        this.b = au7Var;
        this.a = er4Var;
    }

    @Override
    public final void cancel() {
        au7 au7Var = this.b;
        lt ltVar = au7Var.b;
        er4 er4Var = this.a;
        ltVar.remove(er4Var);
        if (pt5.a(au7Var.c, er4Var)) {
            er4Var.a();
            au7Var.c = null;
        }
        er4Var.b.remove(this);
        us4 us4Var = er4Var.c;
        if (us4Var != null) {
            us4Var.invoke();
        }
        er4Var.c = null;
    }
}
