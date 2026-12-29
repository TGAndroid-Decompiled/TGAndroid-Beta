package defpackage;
public final class y5b implements Runnable {
    public final byte a;
    public final b15 b;

    public y5b(b15 b15Var, byte b) {
        this.a = b;
        this.b = b15Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b15 b15Var = this.b;
        switch (b) {
            case 0:
                b15Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                b15Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                b15Var.a(Boolean.FALSE, null);
                return;
            default:
                nm.h3(new y5b(b15Var, (byte) 2));
                return;
        }
    }
}
