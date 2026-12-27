package defpackage;

import android.view.View;
import org.telegram.tgnet.TLMethod;
public final class xw6 implements eo9, ve {
    public final jx6 a;

    public xw6(jx6 jx6Var) {
        this.a = jx6Var;
    }

    @Override
    public final boolean e(int i, View view) {
        jx6 jx6Var = this.a;
        if ((i < jx6Var.H || i >= jx6Var.I) && (i < jx6Var.L || i >= jx6Var.M)) {
            return false;
        }
        ((gx6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        ?? tLMethod = new TLMethod();
        jx6 jx6Var = this.a;
        tLMethod.peer = jx6Var.getMessagesController().n1(-jx6Var.n);
        long j = jx6Var.f;
        if (j == jx6Var.getUserConfig().e()) {
            tLMethod.admin_id = jx6Var.getMessagesController().u1(jx6Var.getUserConfig().f());
        } else {
            tLMethod.admin_id = jx6Var.getMessagesController().s1(j);
        }
        jx6Var.g0 = true;
        jx6Var.getConnectionsManager().sendRequest(tLMethod, new uw6(jx6Var, (byte) 0));
    }
}
