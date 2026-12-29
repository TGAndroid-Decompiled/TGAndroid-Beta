package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zu2 implements Runnable {
    public final byte a;
    public final nbf b;
    public final TLObject c;
    public final TLRPC.TL_error d;

    public zu2(nbf nbfVar, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = nbfVar;
        this.c = tLObject;
        this.d = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = null;
        TLRPC.TL_error tL_error = this.d;
        TLObject tLObject = this.c;
        nbf nbfVar = this.b;
        switch (b) {
            case 0:
                nbfVar.a(tLObject, tL_error);
                return;
            case 1:
                if (tLObject instanceof yid) {
                    obj = ((yid) tLObject).status;
                }
                nbfVar.a(obj, tL_error);
                return;
            case 2:
                if (tLObject instanceof dbd) {
                    obj = (dbd) tLObject;
                }
                nbfVar.a(obj, tL_error);
                return;
            default:
                nbfVar.a(tLObject, tL_error);
                return;
        }
    }
}
