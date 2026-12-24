package defpackage;
public final class zp7 implements Runnable {
    public final byte a;
    public final gq7 b;

    public zp7(gq7 gq7Var, byte b) {
        this.a = b;
        this.b = gq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gq7 gq7Var = this.b;
        switch (b) {
            case 0:
                gq7Var.dismiss();
                return;
            case 1:
                gq7Var.X0(true, false);
                return;
            default:
                gq7Var.X0(true, false);
                return;
        }
    }
}
