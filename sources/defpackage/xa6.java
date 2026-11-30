package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xa6 implements RequestDelegate {
    public final byte a;
    public final ab6 b;

    public xa6(ab6 ab6Var, byte b) {
        this.a = b;
        this.b = ab6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ab6 ab6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    ce7.s1(ab6Var.e).Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                gl.d3(new lt5(ab6Var, tLObject, tL_error, (byte) 15));
                return;
            case 2:
                int i = ab6Var.e;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ce7.s1(i).j4(updates.users, false);
                    ce7.s1(i).c4(updates.chats, false);
                    ce7.s1(i).Y3(updates, false);
                    return;
                } else if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                    gl.d3(new ya6(ab6Var, (byte) 7));
                    return;
                } else {
                    return;
                }
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    ce7.s1(ab6Var.e).Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }
}
