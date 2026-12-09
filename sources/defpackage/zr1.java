package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zr1 implements dl7 {
    public final boolean a;
    public final as1 b;

    public zr1(as1 as1Var, boolean z) {
        this.b = as1Var;
        this.a = z;
    }

    @Override
    public final void g(boolean z) {
        kw1 kw1Var = this.b.b;
        if (z) {
            TLRPC.User user = kw1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                ml7 messagesStorage = kw1Var.getMessagesStorage();
                messagesStorage.a.b(new mk7(messagesStorage, kw1Var.l6, new yr1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        kw1Var.Ha(kw1Var.s4, z);
    }
}
