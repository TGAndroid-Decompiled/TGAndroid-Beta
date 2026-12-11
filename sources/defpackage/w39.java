package defpackage;
public final class w39 implements Runnable {
    public final byte a;
    public final c49 b;

    public w39(c49 c49Var, byte b) {
        this.a = b;
        this.b = c49Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c49 c49Var = this.b;
        switch (b) {
            case 0:
                c49Var.e0 = true;
                return;
            case 1:
                c49Var.v();
                return;
            default:
                if (!c49Var.k0) {
                    dz6 dz6Var = c49Var.J;
                    dz6Var.getClass();
                    dz6Var.f(c49Var);
                    return;
                }
                return;
        }
    }
}
