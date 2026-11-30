package defpackage;
public final class wb4 implements Runnable {
    public final byte a;
    public final dc4 b;
    public final cc4 c;

    public wb4(dc4 dc4Var, cc4 cc4Var, byte b) {
        this.a = b;
        this.b = dc4Var;
        this.c = cc4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cc4 cc4Var = this.c;
        dc4 dc4Var = this.b;
        switch (b) {
            case 0:
                dc4Var.k(cc4Var, null);
                cc4Var.f.freeResources();
                return;
            default:
                cc4Var.l = null;
                dc4Var.H0.remove(cc4Var);
                cc4Var.k = true;
                return;
        }
    }
}
