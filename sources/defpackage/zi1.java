package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zi1 implements RequestDelegate {
    public final byte a;
    public final gj1 b;

    public zi1(gj1 gj1Var, byte b) {
        this.a = b;
        this.b = gj1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        gj1 gj1Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new z31(gj1Var, tLObject, (byte) 27));
                return;
            case 1:
                hm.c3(new z31(gj1Var, tL_error, (byte) 26));
                return;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    hm.c3(new xi1(gj1Var, (byte) 3));
                    return;
                }
                return;
            default:
                hm.c3(new tv0(gj1Var, tL_error, tLObject, (byte) 20));
                return;
        }
    }
}
