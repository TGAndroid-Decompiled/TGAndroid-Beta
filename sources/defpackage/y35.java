package defpackage;

import org.telegram.ui.Wallet.c;
public final class y35 implements Runnable {
    public final byte a;
    public final kfc b;

    public y35(c cVar, kfc kfcVar) {
        this.a = (byte) 0;
        this.b = kfcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kfc kfcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                kfcVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                kfcVar.a(null, "CANCELLED");
                return;
            case 2:
                kfcVar.a(null, "EMPTY");
                return;
            case 3:
                kfcVar.a(Boolean.FALSE, null);
                return;
            case 4:
                kfcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 5:
                kfcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 6:
                fd4.b("StarsController.buy onCanceled");
                hm.c3(new y35(kfcVar, (byte) 3));
                return;
            case 7:
                kfcVar.a(null, Boolean.FALSE);
                return;
            case 8:
                kfcVar.a(null, "Wallet engine is closed");
                return;
            case 9:
                kfcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 10:
                kfcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                kfcVar.a(null, "Recovery phrase is required");
                return;
            case 12:
                kfcVar.a(null, "Transaction hash is required");
                return;
            case 13:
                kfcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 14:
                kfcVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                kfcVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public y35(kfc kfcVar, byte b) {
        this.a = b;
        this.b = kfcVar;
    }
}
