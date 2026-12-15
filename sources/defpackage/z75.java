package defpackage;

import org.telegram.ui.Wallet.c;
public final class z75 implements Runnable {
    public final byte a;
    public final jmc b;

    public z75(c cVar, jmc jmcVar) {
        this.a = (byte) 0;
        this.b = jmcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jmc jmcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                jmcVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                jmcVar.a(null, "CANCELLED");
                return;
            case 2:
                jmcVar.a(null, "EMPTY");
                return;
            case 3:
                jmcVar.a(Boolean.FALSE, null);
                return;
            case 4:
                jmcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 5:
                jmcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 6:
                zf4.b("StarsController.buy onCanceled");
                bm.f3(new z75(jmcVar, (byte) 3));
                return;
            case 7:
                jmcVar.a(null, Boolean.FALSE);
                return;
            case 8:
                jmcVar.a(null, "Wallet engine is closed");
                return;
            case 9:
                jmcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 10:
                jmcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                jmcVar.a(null, "Recovery phrase is required");
                return;
            case 12:
                jmcVar.a(null, "Transaction hash is required");
                return;
            case 13:
                jmcVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 14:
                jmcVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                jmcVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public z75(jmc jmcVar, byte b) {
        this.a = b;
        this.b = jmcVar;
    }
}
