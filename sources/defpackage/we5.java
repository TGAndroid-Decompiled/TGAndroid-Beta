package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class we5 extends una {
    public final vf5 Q2;

    public we5(vf5 vf5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.Q2 = vf5Var;
    }

    @Override
    public final void G0(uo6 uo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = uo6Var.m();
        vf5 vf5Var = this.Q2;
        if (m == 1) {
            vf5Var.X0().m(((TLRPC.Dialog) uo6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            vf5Var.X0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(uo6Var.m()), null, null);
        }
    }
}
