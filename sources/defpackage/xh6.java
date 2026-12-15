package defpackage;
public final class xh6 implements Runnable {
    public final byte a;
    public final uz5 b;
    public final gi6 c;

    public xh6(uz5 uz5Var, gi6 gi6Var, byte b) {
        this.a = b;
        this.b = uz5Var;
        this.c = gi6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gi6 gi6Var = this.c;
        uz5 uz5Var = this.b;
        switch (b) {
            case 0:
                uz5Var.run();
                gi6Var.a();
                return;
            default:
                uz5Var.run();
                gi6Var.a();
                return;
        }
    }
}
