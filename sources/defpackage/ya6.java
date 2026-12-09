package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class ya6 extends nma {
    public final cb6 Q2;

    public ya6(cb6 cb6Var, Context context, String str, String str2, iwb iwbVar) {
        super(context, null, str, false, str2, false, iwbVar);
        this.Q2 = cb6Var;
    }

    @Override
    public final void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (!z) {
            return;
        }
        if (wn6Var != null && wn6Var.m() == 1) {
            long j = ((TLRPC.Dialog) wn6Var.n(0)).id;
            if (j != 0 && j != njc.h(this.a).e()) {
                a0 = kh6.a0(null, null, 2131748922, xi7.s1(this.a).A1(j, true));
            } else {
                a0 = kh6.M0(2131748923, null);
            }
        } else {
            a0 = kh6.a0(null, null, 2131748925, kh6.G(i, "Chats", new Object[0]));
        }
        this.Q2.e(bm.V2(a0));
    }
}
