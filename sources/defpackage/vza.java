package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vza implements RequestDelegate {
    public final byte a = 1;
    public final d3b b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public vza(d3b d3bVar, long j, long j2, xkc xkcVar, long j3) {
        this.b = d3bVar;
        this.c = j;
        this.d = j2;
        this.f = xkcVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                d3b d3bVar = this.b;
                d3bVar.getClass();
                am.f3(new g0b(d3bVar, (ce) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                am.f3(new g0b(this.b, tLObject, this.c, this.d, (xkc) obj, tL_error, this.e));
                return;
        }
    }

    public vza(d3b d3bVar, ce ceVar, long j, long j2, long j3) {
        this.b = d3bVar;
        this.f = ceVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
