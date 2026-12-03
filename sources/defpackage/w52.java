package defpackage;

import org.telegram.tgnet.TLRPC;
public final class w52 implements pj {
    public final byte a;
    public final d62 b;
    public final TLRPC.TL_messageMediaVenue c;

    public w52(d62 d62Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = d62Var;
        this.c = tL_messageMediaVenue;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        d62 d62Var = this.b;
        switch (b) {
            case 0:
                d62Var.F0.b(this.c, d62Var.G0, z, i, 0L);
                d62Var.d.W(true);
                return;
            default:
                d62Var.F0.b(this.c, d62Var.G0, z, i, 0L);
                d62Var.d.W(true);
                return;
        }
    }
}
