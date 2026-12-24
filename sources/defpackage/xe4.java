package defpackage;
public final class xe4 implements Runnable {
    public final byte a;
    public final ef4 b;
    public final df4 c;

    public xe4(ef4 ef4Var, df4 df4Var, byte b) {
        this.a = b;
        this.b = ef4Var;
        this.c = df4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        df4 df4Var = this.c;
        ef4 ef4Var = this.b;
        switch (b) {
            case 0:
                ef4Var.k(df4Var, null);
                df4Var.f.freeResources();
                return;
            default:
                df4Var.l = null;
                ef4Var.I0.remove(df4Var);
                df4Var.k = true;
                return;
        }
    }
}
