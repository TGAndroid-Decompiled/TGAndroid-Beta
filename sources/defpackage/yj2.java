package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class yj2 implements po5 {
    public final vo5 a;
    public final hk2 b;

    public yj2(hk2 hk2Var, vo5 vo5Var) {
        this.b = hk2Var;
        this.a = vo5Var;
    }

    @Override
    public final void g(TLRPC.User user) {
        this.b.F0(user.id, null, null, null, "", true, 0, false);
    }

    @Override
    public final void h(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        hk2 hk2Var = this.b;
        hk2Var.getMessagesController().l(hk2Var.n, hk2Var, arrayList, i, new ey(this, (byte) 6), new b82((byte) 1), null);
    }
}
