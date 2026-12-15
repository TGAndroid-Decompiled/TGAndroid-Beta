package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xa2 implements RequestDelegate {
    public final byte a;
    public final fb2 b;

    public xa2(fb2 fb2Var, byte b) {
        this.a = b;
        this.b = fb2Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        fb2 fb2Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new ip1(fb2Var, tL_error, tLObject, (byte) 13));
                return;
            case 1:
                bm.f3(new za2(fb2Var, (byte) 1));
                return;
            default:
                fb2Var.getClass();
                bm.f3(new za2(fb2Var, (byte) 4));
                return;
        }
    }
}
