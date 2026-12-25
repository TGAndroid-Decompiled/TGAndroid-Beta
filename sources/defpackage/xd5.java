package defpackage;

import org.telegram.ui.Wallet.c;
public final class xd5 implements Runnable {
    public final byte a;
    public final vwc b;

    public xd5(c cVar, vwc vwcVar) {
        this.a = (byte) 0;
        this.b = vwcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vwc vwcVar = this.b;
        switch (b) {
            case 0:
                c.o("getSecretPhrase: password request closed without a result");
                vwcVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                vwcVar.a(null, "CANCELLED");
                return;
            case 2:
                vwcVar.a(null, "EMPTY");
                return;
            case 3:
                vwcVar.a(Boolean.FALSE, null);
                return;
            case 4:
                vwcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 5:
                vwcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 6:
                rk4.b("StarsController.buy onCanceled");
                cn.g3(new xd5(vwcVar, (byte) 3));
                return;
            case 7:
                vwcVar.a(null, Boolean.FALSE);
                return;
            case 8:
                vwcVar.a(null, "Wallet engine is closed");
                return;
            case 9:
                vwcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 10:
                vwcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                vwcVar.a(null, "Recovery phrase is required");
                return;
            case 12:
                vwcVar.a(null, "Transaction hash is required");
                return;
            case 13:
                vwcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 14:
                vwcVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                vwcVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public xd5(vwc vwcVar, byte b) {
        this.a = b;
        this.b = vwcVar;
    }
}
