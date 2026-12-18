package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wq6 implements RequestDelegate {
    public final byte a;
    public final fr6 b;
    public final String c;

    public wq6(fr6 fr6Var, String str, byte b) {
        this.a = b;
        this.b = fr6Var;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        fr6 fr6Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new yq6(fr6Var, tL_error, str, tLObject));
                return;
            default:
                cm.f3(new yq6(fr6Var, tL_error, tLObject, str));
                return;
        }
    }
}
