package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zx0 implements RequestDelegate {
    public final byte a;
    public final ay0 b;

    public zx0(ay0 ay0Var, byte b) {
        this.a = b;
        this.b = ay0Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ay0 ay0Var = this.b;
        switch (b) {
            case 0:
                fy0 fy0Var = ay0Var.d;
                if (tLObject instanceof TLRPC.TL_updates) {
                    oj7.s1(fy0Var.I).Z3((TLRPC.TL_updates) tLObject, false);
                }
                bm.f3(new ex0(fy0Var, (byte) 16));
                return;
            default:
                bm.f3(new xw0(ay0Var, tLObject, tL_error, (byte) 1));
                return;
        }
    }
}
