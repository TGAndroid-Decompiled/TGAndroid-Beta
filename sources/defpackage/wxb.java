package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class wxb extends qla {
    public final yxb Q2;

    public wxb(yxb yxbVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = yxbVar;
    }

    @Override
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = qm6Var.m();
        jyb jybVar = this.Q2.a;
        if (m == 1) {
            jybVar.n0.m(((TLRPC.Dialog) qm6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            jybVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(qm6Var.m()), null, null);
        }
    }
}
