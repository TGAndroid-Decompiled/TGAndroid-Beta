package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vx0 implements RequestDelegate {
    public final byte a;
    public final wx0 b;

    public vx0(wx0 wx0Var, byte b) {
        this.a = b;
        this.b = wx0Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wx0 wx0Var = this.b;
        switch (b) {
            case 0:
                by0 by0Var = wx0Var.d;
                if (tLObject instanceof TLRPC.TL_updates) {
                    pk7.u1(by0Var.I).b4((TLRPC.TL_updates) tLObject, false);
                }
                bm.g3(new ax0(by0Var, (byte) 16));
                return;
            default:
                bm.g3(new tw0(wx0Var, tLObject, tL_error, (byte) 1));
                return;
        }
    }
}
