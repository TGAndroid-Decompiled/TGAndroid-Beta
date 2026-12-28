package defpackage;
public final class yo0 implements Runnable {
    public final byte a;
    public final bp0 b;

    public yo0(bp0 bp0Var, byte b) {
        this.a = b;
        this.b = bp0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bp0 bp0Var = this.b;
        switch (b) {
            case 0:
                bp0Var.dismiss();
                return;
            default:
                bp0Var.onBackPressed();
                return;
        }
    }
}
