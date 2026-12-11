package defpackage;
public final class zh4 implements Runnable {
    public final byte a;
    public final yi4 b;

    public zh4(yi4 yi4Var, byte b) {
        this.a = b;
        this.b = yi4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yi4 yi4Var = this.b;
        switch (b) {
            case 0:
                yi4Var.q0();
                return;
            default:
                yi4Var.p0();
                return;
        }
    }
}
