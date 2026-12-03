package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class xn6 extends yja {
    public final yn6 Q2;

    public xn6(yn6 yn6Var, Context context, String str, String str2, rtb rtbVar) {
        super(context, null, str, false, str2, false, rtbVar);
        this.Q2 = yn6Var;
    }

    @Override
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        bo6 bo6Var = this.Q2.L;
        if (!z) {
            return;
        }
        if (zl6Var != null && zl6Var.m() == 1) {
            long j = ((TLRPC.Dialog) zl6Var.n(0)).id;
            if (j != 0 && j != bo6Var.getUserConfig().e()) {
                a0 = of6.a0(null, null, 2131748930, bo6Var.getMessagesController().A1(j, true));
            } else {
                a0 = of6.M0(2131748931, null);
            }
        } else {
            a0 = of6.a0(null, null, 2131748933, of6.G(i, "Chats", new Object[0]));
        }
        t31 Q = b41.b0(bo6Var).Q(2131624029, 36, ol.T2(a0));
        Q.s = false;
        Q.k(true);
    }
}
