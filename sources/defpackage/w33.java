package defpackage;
public final class w33 implements Runnable {
    public final byte a;
    public final eg1 b;
    public final lf1 c;

    public w33(eg1 eg1Var, lf1 lf1Var, byte b) {
        this.a = b;
        this.b = eg1Var;
        this.c = lf1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lf1 lf1Var = this.c;
        eg1 eg1Var = this.b;
        switch (b) {
            case 0:
                eg1Var.a(lf1Var);
                return;
            default:
                eg1Var.a(lf1Var);
                return;
        }
    }
}
