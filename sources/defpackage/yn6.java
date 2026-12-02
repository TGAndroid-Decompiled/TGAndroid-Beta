package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class yn6 extends zja {
    public final zn6 Q2;

    public yn6(zn6 zn6Var, Context context, String str, String str2, stb stbVar) {
        super(context, null, str, false, str2, false, stbVar);
        this.Q2 = zn6Var;
    }

    @Override
    public final void G0(am6 am6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        co6 co6Var = this.Q2.L;
        if (!z) {
            return;
        }
        if (am6Var != null && am6Var.m() == 1) {
            long j = ((TLRPC.Dialog) am6Var.n(0)).id;
            if (j != 0 && j != co6Var.getUserConfig().e()) {
                a0 = pf6.a0(null, null, 2131748930, co6Var.getMessagesController().A1(j, true));
            } else {
                a0 = pf6.M0(2131748931, null);
            }
        } else {
            a0 = pf6.a0(null, null, 2131748933, pf6.G(i, "Chats", new Object[0]));
        }
        t31 Q = b41.b0(co6Var).Q(2131624029, 36, ol.T2(a0));
        Q.s = false;
        Q.k(true);
    }
}
