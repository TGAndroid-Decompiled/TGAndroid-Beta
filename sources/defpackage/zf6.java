package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zf6 implements RequestDelegate {
    public final byte a;
    public final ig6 b;
    public final String c;

    public zf6(ig6 ig6Var, String str, byte b) {
        this.a = b;
        this.b = ig6Var;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        ig6 ig6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new bg6(ig6Var, tL_error, str, tLObject));
                return;
            default:
                gl.d3(new bg6(ig6Var, tL_error, tLObject, str));
                return;
        }
    }
}
