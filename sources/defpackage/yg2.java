package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class yg2 implements fe5 {
    public final le5 a;
    public final hh2 b;

    public yg2(hh2 hh2Var, le5 le5Var) {
        this.b = hh2Var;
        this.a = le5Var;
    }

    @Override
    public final void f(TLRPC.User user) {
        this.b.x0(user.id, null, null, null, "", true, 0, false);
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        hh2 hh2Var = this.b;
        hh2Var.getMessagesController().l(hh2Var.n, hh2Var, arrayList, i, new gx(this, (byte) 6), new u52((byte) 1), null);
    }
}
