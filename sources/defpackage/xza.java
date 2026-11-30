package defpackage;
public final class xza implements Runnable {
    public final byte a;
    public final af2 b;

    public xza(af2 af2Var, byte b) {
        this.a = b;
        this.b = af2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        af2 af2Var = this.b;
        switch (b) {
            case 0:
                af2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                af2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                af2Var.a(Boolean.FALSE, null);
                return;
            default:
                hl.d3(new xza(af2Var, (byte) 2));
                return;
        }
    }
}
