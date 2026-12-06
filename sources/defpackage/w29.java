package defpackage;
public final class w29 implements Runnable {
    public final byte a;
    public final c39 b;

    public w29(c39 c39Var, byte b) {
        this.a = b;
        this.b = c39Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c39 c39Var = this.b;
        switch (b) {
            case 0:
                c39Var.e0 = true;
                return;
            case 1:
                c39Var.u();
                return;
            default:
                if (!c39Var.k0) {
                    ky6 ky6Var = c39Var.J;
                    ky6Var.getClass();
                    ky6Var.q(c39Var);
                    return;
                }
                return;
        }
    }
}
