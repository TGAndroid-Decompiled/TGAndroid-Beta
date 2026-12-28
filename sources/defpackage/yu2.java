package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yu2 implements Runnable {
    public final byte a;
    public final w7f b;
    public final TLObject c;
    public final TLRPC.TL_error d;

    public yu2(w7f w7fVar, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = w7fVar;
        this.c = tLObject;
        this.d = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = null;
        TLRPC.TL_error tL_error = this.d;
        TLObject tLObject = this.c;
        w7f w7fVar = this.b;
        switch (b) {
            case 0:
                w7fVar.a(tLObject, tL_error);
                return;
            case 1:
                if (tLObject instanceof egd) {
                    obj = ((egd) tLObject).status;
                }
                w7fVar.a(obj, tL_error);
                return;
            case 2:
                if (tLObject instanceof j8d) {
                    obj = (j8d) tLObject;
                }
                w7fVar.a(obj, tL_error);
                return;
            default:
                w7fVar.a(tLObject, tL_error);
                return;
        }
    }
}
