package defpackage;

import org.telegram.ui.Wallet.c;
public final class z55 implements Runnable {
    public final byte a;
    public final yjc b;

    public z55(c cVar, yjc yjcVar) {
        this.a = (byte) 0;
        this.b = yjcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yjc yjcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                yjcVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                yjcVar.a(null, "CANCELLED");
                return;
            case 2:
                yjcVar.a(null, "EMPTY");
                return;
            case 3:
                yjcVar.a(Boolean.FALSE, null);
                return;
            case 4:
                yjcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 5:
                yjcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 6:
                ef4.b("StarsController.buy onCanceled");
                pl.e3(new z55(yjcVar, (byte) 3));
                return;
            case 7:
                yjcVar.a(null, Boolean.FALSE);
                return;
            case 8:
                yjcVar.a(null, "Wallet engine is closed");
                return;
            case 9:
                yjcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 10:
                yjcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                yjcVar.a(null, "Recovery phrase is required");
                return;
            case 12:
                yjcVar.a(null, "Transaction hash is required");
                return;
            case 13:
                yjcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 14:
                yjcVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                yjcVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public z55(yjc yjcVar, byte b) {
        this.a = b;
        this.b = yjcVar;
    }
}
