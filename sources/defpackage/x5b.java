package defpackage;
public final class x5b implements Runnable {
    public final byte a;
    public final kg2 b;

    public x5b(kg2 kg2Var, byte b) {
        this.a = b;
        this.b = kg2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kg2 kg2Var = this.b;
        switch (b) {
            case 0:
                kg2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                kg2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                kg2Var.a(Boolean.FALSE, null);
                return;
            default:
                nm.h3(new x5b(kg2Var, (byte) 2));
                return;
        }
    }
}
