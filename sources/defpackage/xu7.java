package defpackage;
public final class xu7 implements ua1 {
    public final er4 a;
    public final yu7 b;

    public xu7(yu7 yu7Var, er4 er4Var) {
        this.b = yu7Var;
        this.a = er4Var;
    }

    @Override
    public final void cancel() {
        yu7 yu7Var = this.b;
        ks ksVar = yu7Var.b;
        er4 er4Var = this.a;
        ksVar.remove(er4Var);
        if (xt5.a(yu7Var.c, er4Var)) {
            er4Var.a();
            yu7Var.c = null;
        }
        er4Var.b.remove(this);
        us4 us4Var = er4Var.c;
        if (us4Var != null) {
            us4Var.invoke();
        }
        er4Var.c = null;
    }
}
