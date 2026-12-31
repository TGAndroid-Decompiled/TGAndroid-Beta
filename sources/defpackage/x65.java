package defpackage;

import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.Wallet.c;
public final class x65 implements Runnable {
    public final byte a;
    public final rjf b;

    public x65(c cVar, rjf rjfVar) {
        this.a = (byte) 0;
        this.b = rjfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rjf rjfVar = this.b;
        switch (b) {
            case 0:
                c.o("getSecretPhrase: password request closed without a result");
                rjfVar.a(null, "WALLET_SEND_CANCELLED");
                return;
            case 1:
                int i = LocalTranslate.a;
                rjfVar.a(null, Float.valueOf(0.0f));
                return;
            case 2:
                rjfVar.a(null, "CANCELLED");
                return;
            case 3:
                rjfVar.a(null, "EMPTY");
                return;
            case 4:
                rjfVar.a(Boolean.FALSE, null);
                return;
            case 5:
                rjfVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                return;
            case 6:
                rjfVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                return;
            case 7:
                qe4.b("StarsController.buy onCanceled");
                pm.h3(new x65(rjfVar, (byte) 4));
                return;
            case 8:
                rjfVar.a(null, Boolean.FALSE);
                return;
            case 9:
                rjfVar.a(null, "Wallet engine is closed");
                return;
            case 10:
                rjfVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 11:
                rjfVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 12:
                rjfVar.a(null, "Recovery phrase is required");
                return;
            case 13:
                rjfVar.a(null, "Transaction hash is required");
                return;
            case 14:
                rjfVar.a(null, "NO_WALLET_ENGINE");
                return;
            case 15:
                rjfVar.a(null, "NO_WALLET_ENGINE");
                return;
            default:
                rjfVar.a(null, "NO_WALLET_ENGINE");
                return;
        }
    }

    public x65(rjf rjfVar, byte b) {
        this.a = b;
        this.b = rjfVar;
    }
}
