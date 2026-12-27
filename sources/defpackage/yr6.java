package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yr6 implements RequestDelegate {
    public final byte a;
    public final js6 b;
    public final String c;

    public yr6(js6 js6Var, String str, byte b) {
        this.a = b;
        this.b = js6Var;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        js6 js6Var = this.b;
        switch (b) {
            case 0:
                an.h3(new as6(js6Var, tL_error, str, tLObject));
                return;
            default:
                an.h3(new as6(js6Var, tL_error, tLObject, str));
                return;
        }
    }
}
