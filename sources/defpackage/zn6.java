package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class zn6 extends zja {
    public final ao6 Q2;

    public zn6(ao6 ao6Var, Context context, String str, String str2, stb stbVar) {
        super(context, null, str, false, str2, false, stbVar);
        this.Q2 = ao6Var;
    }

    @Override
    public final void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        do6 do6Var = this.Q2.L;
        if (!z) {
            return;
        }
        if (bm6Var != null && bm6Var.m() == 1) {
            long j = ((TLRPC.Dialog) bm6Var.n(0)).id;
            if (j != 0 && j != do6Var.getUserConfig().e()) {
                a0 = qf6.a0(null, null, 2131748930, do6Var.getMessagesController().A1(j, true));
            } else {
                a0 = qf6.M0(2131748931, null);
            }
        } else {
            a0 = qf6.a0(null, null, 2131748933, qf6.G(i, "Chats", new Object[0]));
        }
        u31 Q = c41.b0(do6Var).Q(2131624029, 36, pl.U2(a0));
        Q.s = false;
        Q.k(true);
    }
}
