package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wa2 implements RequestDelegate {
    public final byte a;
    public final eb2 b;

    public wa2(eb2 eb2Var, byte b) {
        this.a = b;
        this.b = eb2Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        eb2 eb2Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new op1(eb2Var, tL_error, tLObject, (byte) 14));
                return;
            case 1:
                bm.g3(new ya2(eb2Var, (byte) 2));
                return;
            default:
                eb2Var.getClass();
                bm.g3(new ya2(eb2Var, (byte) 3));
                return;
        }
    }
}
