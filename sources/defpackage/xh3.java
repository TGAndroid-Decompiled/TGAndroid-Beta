package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class xh3 implements shc {
    public final byte a;
    public final yk3 b;

    public xh3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                yk3Var.Q1 = (Long) obj;
                yk3Var.p5();
                return;
            default:
                yk3Var.p4((TL_account.TL_birthday) obj);
                return;
        }
    }
}
