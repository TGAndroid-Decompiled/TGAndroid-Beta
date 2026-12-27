package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wh7 extends vh7 {
    public final byte C3;
    public final zh7 D3;

    public wh7(zh7 zh7Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.D3 = zh7Var;
        this.C3 = i2;
    }

    @Override
    public final boolean B5() {
        if (this.D3.k) {
            return false;
        }
        return super.B5();
    }

    @Override
    public final void o0(TLRPC.User user) {
        super.o0(user);
        if (this.C3 == 2) {
            this.D3.b(this);
        }
    }
}
