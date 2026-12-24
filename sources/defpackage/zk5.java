package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class zk5 extends jxa {
    public final yl5 T2;

    public zk5(yl5 yl5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.T2 = yl5Var;
    }

    @Override
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = mv6Var.m();
        yl5 yl5Var = this.T2;
        if (m == 1) {
            yl5Var.Y0().m(((TLRPC.Dialog) mv6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            yl5Var.Y0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(mv6Var.m()), null, null);
        }
    }
}
