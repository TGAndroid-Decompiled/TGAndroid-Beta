package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yw6 implements RequestDelegate {
    public final byte a;
    public final nx6 b;

    public yw6(nx6 nx6Var, byte b) {
        this.a = b;
        this.b = nx6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        nx6 nx6Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new ht6(nx6Var, tL_error, (byte) 10));
                return;
            default:
                cn.g3(new xw6(nx6Var, tL_error, tLObject, (byte) 1));
                return;
        }
    }
}
