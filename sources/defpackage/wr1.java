package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wr1 implements sk7 {
    public final byte a;
    public final boolean b;
    public final Object c;

    public wr1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void a(int i) {
        l41 l41Var;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                hw1 hw1Var = ((yr1) obj).b;
                if (i > 0 && hw1Var.getParentActivity() != null) {
                    m41 b0 = m41.b0(hw1Var);
                    if (this.b) {
                        l41Var = l41.H;
                    } else {
                        l41Var = l41.J;
                    }
                    b0.m(l41Var, i, 0, 0, hw1Var.Ha).j();
                    return;
                }
                return;
            default:
                xr1 xr1Var = (xr1) obj;
                hw1 hw1Var2 = xr1Var.b.b;
                if (i >= 50) {
                    TLRPC.Chat chat = hw1Var2.e;
                    TLRPC.User user = hw1Var2.f;
                    boolean z = this.b;
                    ck.r(hw1Var2, true, chat, user, false, false, false, z, new bf1(xr1Var, z));
                    return;
                }
                hw1Var2.Ia(hw1Var2.s4, true);
                return;
        }
    }
}
