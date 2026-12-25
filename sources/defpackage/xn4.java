package defpackage;
public final class xn4 implements Runnable {
    public final byte a;
    public final yn4 b;

    public xn4(yn4 yn4Var, byte b) {
        this.a = b;
        this.b = yn4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yn4 yn4Var = this.b;
        switch (b) {
            case 0:
                yn4Var.d();
                return;
            case 1:
                yn4Var.a();
                return;
            default:
                yn4Var.b(yn4Var.H);
                return;
        }
    }
}
