package defpackage;
public final class wc6 implements Runnable {
    public final byte a;
    public final zc6 b;

    public wc6(zc6 zc6Var, byte b) {
        this.a = b;
        this.b = zc6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zc6 zc6Var = this.b;
        switch (b) {
            case 0:
                zc6Var.b();
                return;
            case 1:
                zc6Var.v(new cof(), false);
                return;
            default:
                zc6Var.c();
                return;
        }
    }
}
