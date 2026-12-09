package defpackage;
public final class xg6 implements Runnable {
    public final byte a;
    public final ry5 b;
    public final gh6 c;

    public xg6(ry5 ry5Var, gh6 gh6Var, byte b) {
        this.a = b;
        this.b = ry5Var;
        this.c = gh6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gh6 gh6Var = this.c;
        ry5 ry5Var = this.b;
        switch (b) {
            case 0:
                ry5Var.run();
                gh6Var.a();
                return;
            default:
                ry5Var.run();
                gh6Var.a();
                return;
        }
    }
}
