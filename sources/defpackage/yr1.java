package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yr1 implements fl7 {
    public final byte a;
    public final boolean b;
    public final Object c;

    public yr1(byte b, Object obj, boolean z) {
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
                kw1 kw1Var = ((as1) obj).b;
                if (i > 0 && kw1Var.getParentActivity() != null) {
                    m41 b0 = m41.b0(kw1Var);
                    if (this.b) {
                        l41Var = l41.H;
                    } else {
                        l41Var = l41.J;
                    }
                    b0.m(l41Var, i, 0, 0, kw1Var.Da).j();
                    return;
                }
                return;
            default:
                zr1 zr1Var = (zr1) obj;
                kw1 kw1Var2 = zr1Var.b.b;
                if (i >= 50) {
                    TLRPC.Chat chat = kw1Var2.e;
                    TLRPC.User user = kw1Var2.f;
                    boolean z = this.b;
                    dk.r(kw1Var2, true, chat, user, false, false, false, z, new cf1(zr1Var, z));
                    return;
                }
                kw1Var2.Ha(kw1Var2.s4, true);
                return;
        }
    }
}
