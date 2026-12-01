package defpackage;
public final class w0b implements Runnable {
    public final byte a;
    public final xx4 b;

    public w0b(xx4 xx4Var, byte b) {
        this.a = b;
        this.b = xx4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xx4 xx4Var = this.b;
        switch (b) {
            case 0:
                xx4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                xx4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                gl.d3(new w0b(xx4Var, (byte) 3));
                return;
            default:
                xx4Var.a(Boolean.FALSE, null);
                return;
        }
    }
}
