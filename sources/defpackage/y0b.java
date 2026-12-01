package defpackage;
public final class y0b implements Runnable {
    public final byte a;
    public final tf2 b;

    public y0b(tf2 tf2Var, byte b) {
        this.a = b;
        this.b = tf2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tf2 tf2Var = this.b;
        switch (b) {
            case 0:
                tf2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                tf2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                tf2Var.a(Boolean.FALSE, null);
                return;
            default:
                gl.d3(new y0b(tf2Var, (byte) 2));
                return;
        }
    }
}
