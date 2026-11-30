package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wl6 implements RequestDelegate {
    public final byte a;
    public final lm6 b;

    public wl6(lm6 lm6Var, byte b) {
        this.a = b;
        this.b = lm6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        lm6 lm6Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new f66(lm6Var, tL_error, (byte) 27));
                return;
            default:
                hl.d3(new vl6(lm6Var, tL_error, tLObject, (byte) 1));
                return;
        }
    }
}
