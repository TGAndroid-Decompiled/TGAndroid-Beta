package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class wb6 extends una {
    public final ac6 Q2;

    public wb6(ac6 ac6Var, Context context, String str, String str2, ayb aybVar) {
        super(context, null, str, false, str2, false, aybVar);
        this.Q2 = ac6Var;
    }

    @Override
    public final void G0(uo6 uo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (!z) {
            return;
        }
        if (uo6Var != null && uo6Var.m() == 1) {
            long j = ((TLRPC.Dialog) uo6Var.n(0)).id;
            if (j != 0 && j != glc.h(this.a).e()) {
                a0 = ii6.a0(null, null, 2131748905, mj7.s1(this.a).A1(j, true));
            } else {
                a0 = ii6.M0(2131748906, null);
            }
        } else {
            a0 = ii6.a0(null, null, 2131748908, ii6.G(i, "Chats", new Object[0]));
        }
        this.Q2.f(bm.V2(a0));
    }
}
