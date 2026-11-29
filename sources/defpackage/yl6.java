package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class yl6 extends dha {
    public final zl6 U2;

    public yl6(zl6 zl6Var, Context context, String str, String str2, wqb wqbVar) {
        super(context, null, str, false, str2, false, wqbVar);
        this.U2 = zl6Var;
    }

    @Override
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        cm6 cm6Var = this.U2.L;
        if (!z) {
            return;
        }
        if (zj6Var != null && zj6Var.m() == 1) {
            long j = ((TLRPC.Dialog) zj6Var.n(0)).id;
            if (j != 0 && j != cm6Var.getUserConfig().e()) {
                a0 = nd6.a0(null, null, 2131748906, cm6Var.getMessagesController().B1(j, true));
            } else {
                a0 = nd6.M0(2131748907, null);
            }
        } else {
            a0 = nd6.a0(null, null, 2131748909, nd6.G(i, "Chats", new Object[0]));
        }
        v31 Q = d41.b0(cm6Var).Q(2131624029, 36, hm.S2(a0));
        Q.s = false;
        Q.k(true);
    }
}
