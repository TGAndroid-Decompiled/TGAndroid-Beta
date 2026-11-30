package defpackage;
public final class wv8 implements Runnable {
    public final byte a;
    public final gw8 b;

    public wv8(gw8 gw8Var, byte b) {
        this.a = b;
        this.b = gw8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gw8 gw8Var = this.b;
        switch (b) {
            case 0:
                gw8Var.b();
                return;
            case 1:
                gw8Var.c();
                return;
            case 2:
                gw8Var.f(false);
                return;
            default:
                gw8Var.d();
                return;
        }
    }
}
