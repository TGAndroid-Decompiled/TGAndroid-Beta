package defpackage;
public final class z61 implements Runnable {
    public final byte a;
    public final g71 b;

    public z61(g71 g71Var, byte b) {
        this.a = b;
        this.b = g71Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g71 g71Var = this.b;
        switch (b) {
            case 0:
                g71Var.q0();
                return;
            case 1:
                g71Var.u0();
                return;
            default:
                z61 z61Var = g71Var.e;
                cn.r(z61Var);
                cn.h3(z61Var, 5000L);
                return;
        }
    }
}
