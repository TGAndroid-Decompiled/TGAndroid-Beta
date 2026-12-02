package defpackage;
public final class wn0 implements Runnable {
    public final byte a;
    public final ao0 b;

    public wn0(ao0 ao0Var, byte b) {
        this.a = b;
        this.b = ao0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ao0 ao0Var = this.b;
        switch (b) {
            case 0:
                ao0Var.dismiss();
                return;
            default:
                ao0Var.onBackPressed();
                return;
        }
    }
}
