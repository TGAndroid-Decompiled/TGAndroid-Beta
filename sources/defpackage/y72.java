package defpackage;

import org.telegram.tgnet.TLRPC;
public final class y72 implements cl {
    public final byte a;
    public final f82 b;
    public final TLRPC.TL_messageMediaVenue c;

    public y72(f82 f82Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = f82Var;
        this.c = tL_messageMediaVenue;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        f82 f82Var = this.b;
        switch (b) {
            case 0:
                f82Var.I0.b(this.c, f82Var.J0, z, i, 0L);
                f82Var.d.V(true);
                return;
            default:
                f82Var.I0.b(this.c, f82Var.J0, z, i, 0L);
                f82Var.d.V(true);
                return;
        }
    }
}
