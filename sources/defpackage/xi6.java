package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xi6 implements RequestDelegate {
    public final byte a;
    public final gj6 b;
    public final String c;

    public xi6(gj6 gj6Var, String str, byte b) {
        this.a = b;
        this.b = gj6Var;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        gj6 gj6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new zi6(gj6Var, tL_error, str, tLObject));
                return;
            default:
                pl.e3(new zi6(gj6Var, tL_error, tLObject, str));
                return;
        }
    }
}
