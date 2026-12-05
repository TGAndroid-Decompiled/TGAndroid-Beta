package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yn6 implements RequestDelegate {
    public final byte a;
    public final no6 b;

    public yn6(no6 no6Var, byte b) {
        this.a = b;
        this.b = no6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        no6 no6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new e86(no6Var, tL_error, (byte) 28));
                return;
            default:
                pl.e3(new xn6(no6Var, tL_error, tLObject, (byte) 1));
                return;
        }
    }
}
