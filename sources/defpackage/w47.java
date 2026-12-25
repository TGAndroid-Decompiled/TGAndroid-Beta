package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class w47 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final long c;
    public final li0 d;

    public w47(li0 li0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = li0Var;
        this.b = z;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        li0 li0Var = this.d;
        switch (b) {
            case 0:
                cn.g3(new k91((i57) li0Var, tLObject, this.b, this.c, (byte) 4));
                return;
            default:
                cn.g3(new k91((cq7) li0Var, tLObject, this.b, this.c, (byte) 6));
                return;
        }
    }
}
