package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class yd5 extends gma {
    public final xe5 Q2;

    public yd5(xe5 xe5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.Q2 = xe5Var;
    }

    @Override
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = vn6Var.m();
        xe5 xe5Var = this.Q2;
        if (m == 1) {
            xe5Var.X0().m(((TLRPC.Dialog) vn6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            xe5Var.X0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(vn6Var.m()), null, null);
        }
    }
}
