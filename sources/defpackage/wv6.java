package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wv6 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final long c;
    public final ph0 d;

    public wv6(ph0 ph0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = ph0Var;
        this.b = z;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ph0 ph0Var = this.d;
        switch (b) {
            case 0:
                nm.h3(new b81((sy6) ph0Var, tLObject, this.b, this.c, (byte) 4));
                return;
            default:
                nm.h3(new b81((gj7) ph0Var, tLObject, this.b, this.c, (byte) 6));
                return;
        }
    }
}
