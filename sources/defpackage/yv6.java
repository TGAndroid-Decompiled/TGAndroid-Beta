package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yv6 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final long c;
    public final og0 d;

    public yv6(og0 og0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = og0Var;
        this.b = z;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        og0 og0Var = this.d;
        switch (b) {
            case 0:
                ol.d3(new h71((hw6) og0Var, tLObject, this.b, this.c, (byte) 4));
                return;
            default:
                ol.d3(new h71((zg7) og0Var, tLObject, this.b, this.c, (byte) 5));
                return;
        }
    }
}
