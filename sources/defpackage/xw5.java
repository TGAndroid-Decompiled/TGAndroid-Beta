package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xw5 implements RequestDelegate {
    public final byte a;
    public final ax5 b;

    public xw5(ax5 ax5Var, byte b) {
        this.a = b;
        this.b = ax5Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ax5 ax5Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new yw5(ax5Var, tL_error, tLObject, (byte) 0));
                return;
            default:
                pl.e3(new oh5(ax5Var, tL_error, (byte) 13));
                return;
        }
    }
}
