package defpackage;
public final class xya implements Runnable {
    public final byte a;
    public final wf2 b;

    public xya(wf2 wf2Var, byte b) {
        this.a = b;
        this.b = wf2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wf2 wf2Var = this.b;
        switch (b) {
            case 0:
                wf2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 1:
                wf2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 2:
                wf2Var.a(Boolean.FALSE, null);
                return;
            default:
                hm.c3(new xya(wf2Var, (byte) 2));
                return;
        }
    }
}
