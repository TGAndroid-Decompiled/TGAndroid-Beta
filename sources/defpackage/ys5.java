package defpackage;
public final class ys5 implements Runnable {
    public final byte a;
    public final bt5 b;

    public ys5(bt5 bt5Var, byte b) {
        this.a = b;
        this.b = bt5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bt5 bt5Var = this.b;
        switch (b) {
            case 0:
                h11 h11Var = bt5Var.A;
                if (h11Var != null) {
                    bt5Var.a.g(h11Var);
                    bt5Var.A = null;
                    return;
                }
                return;
            default:
                bt5Var.a(null, true, null);
                return;
        }
    }
}
