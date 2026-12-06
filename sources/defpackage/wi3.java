package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class wi3 implements mkc {
    public final byte a;
    public final xl3 b;

    public wi3(xl3 xl3Var, byte b) {
        this.a = b;
        this.b = xl3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        xl3 xl3Var = this.b;
        switch (b) {
            case 0:
                xl3Var.Q1 = (Long) obj;
                xl3Var.q5();
                return;
            default:
                xl3Var.q4((TL_account.TL_birthday) obj);
                return;
        }
    }
}
