package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xr1 implements qk7 {
    public final boolean a;
    public final yr1 b;

    public xr1(yr1 yr1Var, boolean z) {
        this.b = yr1Var;
        this.a = z;
    }

    @Override
    public final void f(boolean z) {
        hw1 hw1Var = this.b.b;
        if (z) {
            TLRPC.User user = hw1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                zk7 messagesStorage = hw1Var.getMessagesStorage();
                messagesStorage.a.b(new zj7(messagesStorage, hw1Var.l6, new wr1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        hw1Var.Ia(hw1Var.s4, z);
    }
}
