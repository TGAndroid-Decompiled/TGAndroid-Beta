package defpackage;

import org.telegram.tgnet.TLRPC;
public final class z57 extends y57 {
    public final byte u3;
    public final c67 v3;

    public z57(c67 c67Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.v3 = c67Var;
        this.u3 = i2;
    }

    @Override
    public final boolean m5() {
        if (this.v3.k) {
            return false;
        }
        return super.m5();
    }

    @Override
    public final void n0(TLRPC.User user) {
        super.n0(user);
        if (this.u3 == 2) {
            this.v3.b(this);
        }
    }
}
