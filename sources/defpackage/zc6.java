package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zc6 implements RequestDelegate {
    public final byte a;
    public final cd6 b;

    public zc6(cd6 cd6Var, byte b) {
        this.a = b;
        this.b = cd6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        cd6 cd6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    fg7.s1(cd6Var.e).Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                gl.d3(new uv5(this.b, tLObject, tL_error, false, (byte) 14));
                return;
            case 2:
                int i = cd6Var.e;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    fg7.s1(i).j4(updates.users, false);
                    fg7.s1(i).c4(updates.chats, false);
                    fg7.s1(i).Y3(updates, false);
                    return;
                } else if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                    gl.d3(new ad6(cd6Var, (byte) 7));
                    return;
                } else {
                    return;
                }
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    fg7.s1(cd6Var.e).Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }
}
