package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class xo0 implements RequestDelegate {
    public final byte a;
    public final yjf b;
    public final yjf c;

    public xo0(yjf yjfVar, yjf yjfVar2, byte b) {
        this.a = b;
        this.b = yjfVar;
        this.c = yjfVar2;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        switch (this.a) {
            case 0:
                pm.h3(new ft6(jxbVar, this.b, this.c));
                return;
            default:
                pm.h3(new ic7(jxbVar, this.b, tLObject, this.c, (byte) 9));
                return;
        }
    }
}
