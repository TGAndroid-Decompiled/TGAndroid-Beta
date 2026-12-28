package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wj6 implements RequestDelegate {
    public final byte a;
    public final ek6 b;

    public wj6(ek6 ek6Var, byte b) {
        this.a = b;
        this.b = ek6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ek6 ek6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    ek6Var.getMessagesController().f4((ezc) tLObject, false);
                    return;
                }
                return;
            case 1:
                if (tL_error == null) {
                    ek6Var.getMessagesController().f4((ezc) tLObject, false);
                    return;
                }
                return;
            default:
                if (tLObject instanceof x9d) {
                    x9d x9dVar = (x9d) tLObject;
                    ek6Var.getMessagesController().d4(x9dVar.pts, -1, x9dVar.pts_count);
                    return;
                }
                ek6Var.getClass();
                return;
        }
    }
}
