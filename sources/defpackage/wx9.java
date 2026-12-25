package defpackage;
public final class wx9 implements Runnable {
    public final byte a;
    public final az9 b;
    public final eo9 c;

    public wx9(az9 az9Var, eo9 eo9Var, byte b) {
        this.a = b;
        this.b = az9Var;
        this.c = eo9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eo9 eo9Var = this.c;
        az9 az9Var = this.b;
        switch (b) {
            case 0:
                az9Var.setItemAnimator(eo9Var);
                return;
            case 1:
                az9Var.setItemAnimator(eo9Var);
                return;
            default:
                az9Var.setItemAnimator(eo9Var);
                return;
        }
    }
}
