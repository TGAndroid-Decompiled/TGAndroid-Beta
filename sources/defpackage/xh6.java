package defpackage;
public final class xh6 implements Runnable {
    public final byte a;
    public final oz5 b;
    public final gi6 c;

    public xh6(oz5 oz5Var, gi6 gi6Var, byte b) {
        this.a = b;
        this.b = oz5Var;
        this.c = gi6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gi6 gi6Var = this.c;
        oz5 oz5Var = this.b;
        switch (b) {
            case 0:
                oz5Var.run();
                gi6Var.a();
                return;
            default:
                oz5Var.run();
                gi6Var.a();
                return;
        }
    }
}
