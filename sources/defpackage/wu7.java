package defpackage;
public final class wu7 implements k56, ua1 {
    public final f56 a;
    public final er4 b;
    public xu7 c;
    public final yu7 d;

    public wu7(yu7 yu7Var, f56 f56Var, er4 er4Var) {
        er4Var.getClass();
        this.d = yu7Var;
        this.a = f56Var;
        this.b = er4Var;
        f56Var.a(this);
    }

    @Override
    public final void b(n56 n56Var, d56 d56Var) {
        if (d56Var == d56.ON_START) {
            yu7 yu7Var = this.d;
            ks ksVar = yu7Var.b;
            er4 er4Var = this.b;
            ksVar.addLast(er4Var);
            xu7 xu7Var = new xu7(yu7Var, er4Var);
            er4Var.b.add(xu7Var);
            yu7Var.c();
            er4Var.c = new t03(0, yu7Var, yu7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = xu7Var;
        } else if (d56Var == d56.ON_STOP) {
            xu7 xu7Var2 = this.c;
            if (xu7Var2 != null) {
                xu7Var2.cancel();
            }
        } else if (d56Var == d56.ON_DESTROY) {
            cancel();
        }
    }

    @Override
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        xu7 xu7Var = this.c;
        if (xu7Var != null) {
            xu7Var.cancel();
        }
        this.c = null;
    }
}
