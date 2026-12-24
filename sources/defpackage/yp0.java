package defpackage;
public final class yp0 implements Runnable {
    public final byte a;
    public final cq0 b;

    public yp0(cq0 cq0Var, byte b) {
        this.a = b;
        this.b = cq0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cq0 cq0Var = this.b;
        switch (b) {
            case 0:
                cq0Var.dismiss();
                return;
            default:
                cq0Var.onBackPressed();
                return;
        }
    }
}
