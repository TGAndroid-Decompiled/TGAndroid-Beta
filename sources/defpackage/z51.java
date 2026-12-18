package defpackage;
public final class z51 implements Runnable {
    public final byte a;
    public final g61 b;

    public z51(g61 g61Var, byte b) {
        this.a = b;
        this.b = g61Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g61 g61Var = this.b;
        switch (b) {
            case 0:
                g61Var.q0();
                return;
            case 1:
                g61Var.u0();
                return;
            default:
                z51 z51Var = g61Var.e;
                cm.r(z51Var);
                cm.g3(z51Var, 5000L);
                return;
        }
    }
}
