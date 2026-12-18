package defpackage;
public final class yo0 implements Runnable {
    public final byte a;
    public final cp0 b;

    public yo0(cp0 cp0Var, byte b) {
        this.a = b;
        this.b = cp0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cp0 cp0Var = this.b;
        switch (b) {
            case 0:
                cp0Var.dismiss();
                return;
            default:
                cp0Var.onBackPressed();
                return;
        }
    }
}
