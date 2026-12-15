package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class yb6 extends wna {
    public final cc6 Q2;

    public yb6(cc6 cc6Var, Context context, String str, String str2, cyb cybVar) {
        super(context, null, str, false, str2, false, cybVar);
        this.Q2 = cc6Var;
    }

    @Override
    public final void G0(wo6 wo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (!z) {
            return;
        }
        if (wo6Var != null && wo6Var.m() == 1) {
            long j = ((TLRPC.Dialog) wo6Var.n(0)).id;
            if (j != 0 && j != ilc.h(this.a).e()) {
                a0 = ki6.a0(null, null, 2131748905, oj7.s1(this.a).A1(j, true));
            } else {
                a0 = ki6.M0(2131748906, null);
            }
        } else {
            a0 = ki6.a0(null, null, 2131748908, ki6.G(i, "Chats", new Object[0]));
        }
        this.Q2.f(bm.V2(a0));
    }
}
