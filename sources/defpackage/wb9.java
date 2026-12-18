package defpackage;
public final class wb9 implements Runnable {
    public final byte a;
    public final cc9 b;

    public wb9(cc9 cc9Var, byte b) {
        this.a = b;
        this.b = cc9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cc9 cc9Var = this.b;
        switch (b) {
            case 0:
                cc9Var.h0 = true;
                return;
            case 1:
                cc9Var.r();
                return;
            default:
                if (!cc9Var.n0) {
                    w57 w57Var = cc9Var.M;
                    w57Var.getClass();
                    w57Var.V(cc9Var);
                    return;
                }
                return;
        }
    }
}
