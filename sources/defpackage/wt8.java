package defpackage;
public final class wt8 implements Runnable {
    public final byte a;
    public final zt8 b;

    public wt8(zt8 zt8Var, byte b) {
        this.a = b;
        this.b = zt8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zt8 zt8Var = this.b;
        switch (b) {
            case 0:
                zt8Var.a(true);
                return;
            default:
                zt8Var.d();
                return;
        }
    }
}
