package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ya7 extends xa7 {
    public final byte C3;
    public final bb7 D3;

    public ya7(bb7 bb7Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.D3 = bb7Var;
        this.C3 = i2;
    }

    @Override
    public final boolean C5() {
        if (this.D3.k) {
            return false;
        }
        return super.C5();
    }

    @Override
    public final void o0(qzc qzcVar) {
        super.o0(qzcVar);
        if (this.C3 == 2) {
            this.D3.b(this);
        }
    }
}
