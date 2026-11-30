package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wu5 implements RequestDelegate {
    public final byte a;
    public final yu5 b;

    public wu5(yu5 yu5Var, byte b) {
        this.a = b;
        this.b = yu5Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        yu5 yu5Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new ou5(yu5Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                hl.d3(new qi5(yu5Var, tL_error, (byte) 12));
                return;
        }
    }
}
