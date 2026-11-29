package defpackage;
public final class z41 implements Runnable {
    public final byte a;
    public final g51 b;

    public z41(g51 g51Var, byte b) {
        this.a = b;
        this.b = g51Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g51 g51Var = this.b;
        switch (b) {
            case 0:
                g51Var.j0();
                return;
            case 1:
                g51Var.n0();
                return;
            default:
                z41 z41Var = g51Var.e;
                hm.r(z41Var);
                hm.d3(z41Var, 5000L);
                return;
        }
    }
}
