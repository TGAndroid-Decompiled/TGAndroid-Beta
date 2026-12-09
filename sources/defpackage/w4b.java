package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class w4b implements RequestDelegate {
    public final byte a;
    public final s5b b;

    public w4b(s5b s5bVar, byte b) {
        this.a = b;
        this.b = s5bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        s5b s5bVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new y3b(s5bVar, tLObject, (byte) 1));
                return;
            case 1:
                bm.f3(new y3b(s5bVar, tLObject, (byte) 2));
                return;
            case 2:
                bm.f3(new y3b(s5bVar, tLObject, (byte) 3));
                return;
            case 3:
                bm.f3(new y3b(s5bVar, tLObject, (byte) 4));
                return;
            default:
                bm.f3(new y3b(s5bVar, tLObject, (byte) 0));
                return;
        }
    }
}
