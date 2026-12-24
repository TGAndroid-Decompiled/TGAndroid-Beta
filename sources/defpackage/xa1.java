package defpackage;
public final class xa1 implements Runnable {
    public final byte a;
    public final za1 b;

    public xa1(za1 za1Var, byte b) {
        this.a = b;
        this.b = za1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        za1 za1Var = this.b;
        switch (b) {
            case 0:
                za1Var.x = false;
                za1Var.c();
                return;
            default:
                za1Var.a.setVisibility(4);
                return;
        }
    }
}
