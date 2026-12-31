package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class xua implements RequestDelegate {
    public final byte a = 1;
    public final zxa b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public xua(zxa zxaVar, long j, long j2, yjf yjfVar, long j3) {
        this.b = zxaVar;
        this.c = j;
        this.d = j2;
        this.f = yjfVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                zxa zxaVar = this.b;
                zxaVar.getClass();
                pm.h3(new qva(zxaVar, (bf) obj, tLObject, this.c, this.d, this.e, jxbVar));
                return;
            default:
                pm.h3(new qva(this.b, tLObject, this.c, this.d, (yjf) obj, jxbVar, this.e));
                return;
        }
    }

    public xua(zxa zxaVar, bf bfVar, long j, long j2, long j3) {
        this.b = zxaVar;
        this.f = bfVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
