package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class ye5 extends wna {
    public final xf5 Q2;

    public ye5(xf5 xf5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.Q2 = xf5Var;
    }

    @Override
    public final void G0(wo6 wo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = wo6Var.m();
        xf5 xf5Var = this.Q2;
        if (m == 1) {
            xf5Var.X0().m(((TLRPC.Dialog) wo6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            xf5Var.X0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(wo6Var.m()), null, null);
        }
    }
}
