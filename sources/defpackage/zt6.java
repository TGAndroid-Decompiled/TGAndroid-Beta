package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zt6 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final long c;
    public final rg0 d;

    public zt6(rg0 rg0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = rg0Var;
        this.b = z;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        rg0 rg0Var = this.d;
        switch (b) {
            case 0:
                hm.c3(new j71((iu6) rg0Var, tLObject, this.b, this.c, (byte) 4));
                return;
            default:
                hm.c3(new j71((ye7) rg0Var, tLObject, this.b, this.c, (byte) 5));
                return;
        }
    }
}
