package defpackage;
public final class y69 implements Runnable {
    public final byte a;
    public final e79 b;

    public y69(e79 e79Var, byte b) {
        this.a = b;
        this.b = e79Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e79 e79Var = this.b;
        switch (b) {
            case 0:
                e79Var.e0 = true;
                return;
            case 1:
                e79Var.x();
                return;
            default:
                if (!e79Var.k0) {
                    g17 g17Var = e79Var.J;
                    g17Var.getClass();
                    g17Var.f(e79Var);
                    return;
                }
                return;
        }
    }
}
