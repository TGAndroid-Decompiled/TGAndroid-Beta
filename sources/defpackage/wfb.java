package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wfb implements RequestDelegate {
    public final byte a;
    public final sgb b;

    public wfb(sgb sgbVar, byte b) {
        this.a = b;
        this.b = sgbVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        sgb sgbVar = this.b;
        switch (b) {
            case 0:
                an.h3(new xeb(sgbVar, tLObject, (byte) 1));
                return;
            case 1:
                an.h3(new xeb(sgbVar, tLObject, (byte) 2));
                return;
            case 2:
                an.h3(new xeb(sgbVar, tLObject, (byte) 3));
                return;
            case 3:
                an.h3(new xeb(sgbVar, tLObject, (byte) 4));
                return;
            default:
                an.h3(new xeb(sgbVar, tLObject, (byte) 0));
                return;
        }
    }
}
