package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ywa implements RequestDelegate {
    public final byte a = 1;
    public final xza b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public ywa(xza xzaVar, long j, long j2, vhc vhcVar, long j3) {
        this.b = xzaVar;
        this.c = j;
        this.d = j2;
        this.f = vhcVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                xza xzaVar = this.b;
                xzaVar.getClass();
                gl.d3(new exa(xzaVar, (hd) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                gl.d3(new exa(this.b, tLObject, this.c, this.d, (vhc) obj, tL_error, this.e));
                return;
        }
    }

    public ywa(xza xzaVar, hd hdVar, long j, long j2, long j3) {
        this.b = xzaVar;
        this.f = hdVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
