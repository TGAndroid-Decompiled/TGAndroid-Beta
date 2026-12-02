package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wi6 implements RequestDelegate {
    public final byte a;
    public final fj6 b;
    public final String c;

    public wi6(fj6 fj6Var, String str, byte b) {
        this.a = b;
        this.b = fj6Var;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        fj6 fj6Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new yi6(fj6Var, tL_error, str, tLObject));
                return;
            default:
                ol.d3(new yi6(fj6Var, tL_error, tLObject, str));
                return;
        }
    }
}
