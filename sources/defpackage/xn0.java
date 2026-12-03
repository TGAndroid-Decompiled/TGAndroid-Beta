package defpackage;
public final class xn0 implements Runnable {
    public final byte a;
    public final bo0 b;

    public xn0(bo0 bo0Var, byte b) {
        this.a = b;
        this.b = bo0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bo0 bo0Var = this.b;
        switch (b) {
            case 0:
                bo0Var.dismiss();
                return;
            default:
                bo0Var.onBackPressed();
                return;
        }
    }
}
