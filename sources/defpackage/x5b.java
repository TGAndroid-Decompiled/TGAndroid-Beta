package defpackage;
public final class x5b implements Runnable {
    public final byte a;
    public final xg2 b;

    public x5b(xg2 xg2Var, byte b) {
        this.a = b;
        this.b = xg2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xg2 xg2Var = this.b;
        switch (b) {
            case 0:
                xg2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                xg2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                xg2Var.a(Boolean.FALSE, null);
                return;
            default:
                bm.f3(new x5b(xg2Var, (byte) 2));
                return;
        }
    }
}
