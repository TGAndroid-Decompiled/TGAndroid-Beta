package defpackage;

import org.telegram.ui.Wallet.c;
public final class y35 implements Runnable {
    public final byte a;
    public final ggc b;

    public y35(c cVar, ggc ggcVar) {
        this.a = (byte) 0;
        this.b = ggcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ggc ggcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                ggcVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                ggcVar.a(null, "CANCELLED");
                return;
            case 2:
                ggcVar.a(null, "EMPTY");
                return;
            case 3:
                ggcVar.a(Boolean.FALSE, null);
                return;
            case 4:
                ggcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 5:
                ggcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 6:
                ed4.b("StarsController.buy onCanceled");
                hl.d3(new y35(ggcVar, (byte) 3));
                return;
            case 7:
                ggcVar.a(null, Boolean.FALSE);
                return;
            case 8:
                ggcVar.a(null, "Wallet engine is closed");
                return;
            case 9:
                ggcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 10:
                ggcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                ggcVar.a(null, "Recovery phrase is required");
                return;
            case 12:
                ggcVar.a(null, "Transaction hash is required");
                return;
            case 13:
                ggcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 14:
                ggcVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                ggcVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public y35(ggc ggcVar, byte b) {
        this.a = b;
        this.b = ggcVar;
    }
}
