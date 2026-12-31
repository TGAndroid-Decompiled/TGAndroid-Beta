package defpackage;
public final class zya implements Runnable {
    public final byte a;
    public final ye2 b;

    public zya(ye2 ye2Var, byte b) {
        this.a = b;
        this.b = ye2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ye2 ye2Var = this.b;
        switch (b) {
            case 0:
                ye2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                ye2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                ye2Var.a(Boolean.FALSE, null);
                return;
            default:
                pm.h3(new zya(ye2Var, (byte) 2));
                return;
        }
    }
}
