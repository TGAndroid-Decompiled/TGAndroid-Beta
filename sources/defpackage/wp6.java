package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class wp6 extends nma {
    public final xp6 Q2;

    public wp6(xp6 xp6Var, Context context, String str, String str2, iwb iwbVar) {
        super(context, null, str, false, str2, false, iwbVar);
        this.Q2 = xp6Var;
    }

    @Override
    public final void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        aq6 aq6Var = this.Q2.L;
        if (!z) {
            return;
        }
        if (wn6Var != null && wn6Var.m() == 1) {
            long j = ((TLRPC.Dialog) wn6Var.n(0)).id;
            if (j != 0 && j != aq6Var.getUserConfig().e()) {
                a0 = kh6.a0(null, null, 2131748922, aq6Var.getMessagesController().A1(j, true));
            } else {
                a0 = kh6.M0(2131748923, null);
            }
        } else {
            a0 = kh6.a0(null, null, 2131748925, kh6.G(i, "Chats", new Object[0]));
        }
        e41 Q = m41.b0(aq6Var).Q(2131624029, 36, bm.V2(a0));
        Q.s = false;
        Q.k(true);
    }
}
