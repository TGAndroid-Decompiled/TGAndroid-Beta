package defpackage;
public final class xy8 implements Runnable {
    public final byte a;
    public final az8 b;

    public xy8(az8 az8Var, byte b) {
        this.a = b;
        this.b = az8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        az8 az8Var = this.b;
        switch (b) {
            case 0:
                az8Var.a(true);
                return;
            default:
                az8Var.d();
                return;
        }
    }
}
