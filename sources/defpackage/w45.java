package defpackage;

import org.telegram.ui.Wallet.c;
public final class w45 implements Runnable {
    public final byte a;
    public final lhc b;

    public w45(c cVar, lhc lhcVar) {
        this.a = (byte) 0;
        this.b = lhcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lhc lhcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                lhcVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                lhcVar.a(null, "CANCELLED");
                return;
            case 2:
                lhcVar.a(null, "EMPTY");
                return;
            case 3:
                lhcVar.a(Boolean.FALSE, null);
                return;
            case 4:
                lhcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 5:
                lhcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 6:
                ae4.b("StarsController.buy onCanceled");
                gl.d3(new w45(lhcVar, (byte) 3));
                return;
            case 7:
                lhcVar.a(null, Boolean.FALSE);
                return;
            case 8:
                lhcVar.a(null, "Wallet engine is closed");
                return;
            case 9:
                lhcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 10:
                lhcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                lhcVar.a(null, "Recovery phrase is required");
                return;
            case 12:
                lhcVar.a(null, "Transaction hash is required");
                return;
            case 13:
                lhcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 14:
                lhcVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                lhcVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public w45(lhc lhcVar, byte b) {
        this.a = b;
        this.b = lhcVar;
    }
}
