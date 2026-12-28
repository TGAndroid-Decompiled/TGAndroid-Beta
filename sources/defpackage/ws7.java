package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ws7 implements RequestDelegate {
    public final byte a;
    public final st7 b;

    public ws7(st7 st7Var, byte b) {
        this.a = b;
        this.b = st7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        st7 st7Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new yj7(st7Var, tLObject, (byte) 21));
                return;
            default:
                if (tLObject instanceof ezc) {
                    st7Var.getMessagesController().f4((ezc) tLObject, false);
                    return;
                } else {
                    st7Var.getClass();
                    return;
                }
        }
    }
}
