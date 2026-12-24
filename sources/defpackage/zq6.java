package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zq6 implements RequestDelegate {
    public final byte a;
    public final or6 b;

    public zq6(or6 or6Var, byte b) {
        this.a = b;
        this.b = or6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        or6 or6Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new xo6(or6Var, tL_error, (byte) 2));
                return;
            default:
                bm.g3(new yq6(or6Var, tL_error, tLObject, (byte) 1));
                return;
        }
    }
}
