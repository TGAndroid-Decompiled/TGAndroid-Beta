package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class xa6 extends gma {
    public final bb6 Q2;

    public xa6(bb6 bb6Var, Context context, String str, String str2, ewb ewbVar) {
        super(context, null, str, false, str2, false, ewbVar);
        this.Q2 = bb6Var;
    }

    @Override
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (!z) {
            return;
        }
        if (vn6Var != null && vn6Var.m() == 1) {
            long j = ((TLRPC.Dialog) vn6Var.n(0)).id;
            if (j != 0 && j != djc.h(this.a).e()) {
                a0 = jh6.a0(null, null, 2131748914, li7.s1(this.a).A1(j, true));
            } else {
                a0 = jh6.M0(2131748915, null);
            }
        } else {
            a0 = jh6.a0(null, null, 2131748917, jh6.G(i, "Chats", new Object[0]));
        }
        this.Q2.f(am.V2(a0));
    }
}
