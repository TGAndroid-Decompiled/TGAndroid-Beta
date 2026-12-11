package defpackage;

import org.telegram.tgnet.TLRPC;
public final class z72 implements g62, ud, xk7 {
    public final byte a;
    public final xkc b;

    public z72(xkc xkcVar, byte b) {
        this.a = b;
        this.b = xkcVar;
    }

    @Override
    public final void a(String str) {
        this.b.a(str);
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new xo8(messageMedia));
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        xkc xkcVar = this.b;
        switch (b) {
            case 1:
                if (xkcVar != null) {
                    xkcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                xkcVar.a(ceVar.h(i, true, true));
                return;
        }
    }
}
