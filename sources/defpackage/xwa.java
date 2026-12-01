package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xwa implements RequestDelegate {
    public final byte a = 1;
    public final wza b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public xwa(wza wzaVar, long j, long j2, shc shcVar, long j3) {
        this.b = wzaVar;
        this.c = j;
        this.d = j2;
        this.f = shcVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                wza wzaVar = this.b;
                wzaVar.getClass();
                gl.d3(new dxa(wzaVar, (hd) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                gl.d3(new dxa(this.b, tLObject, this.c, this.d, (shc) obj, tL_error, this.e));
                return;
        }
    }

    public xwa(wza wzaVar, hd hdVar, long j, long j2, long j3) {
        this.b = wzaVar;
        this.f = hdVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
