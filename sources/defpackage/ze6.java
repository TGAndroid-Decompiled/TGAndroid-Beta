package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ze6 implements RequestDelegate {
    public final byte a;
    public final hf6 b;

    public ze6(hf6 hf6Var, byte b) {
        this.a = b;
        this.b = hf6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hf6 hf6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    hf6Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                if (tL_error == null) {
                    hf6Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            default:
                if (tLObject instanceof TLRPC.TL_messages_affectedMessages) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    hf6Var.getMessagesController().X3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                    return;
                }
                hf6Var.getClass();
                return;
        }
    }
}
