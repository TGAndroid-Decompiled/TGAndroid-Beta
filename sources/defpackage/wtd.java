package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class wtd extends bxa {
    public final ytd T2;

    public wtd(ytd ytdVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.T2 = ytdVar;
    }

    @Override
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = fv6Var.m();
        jud judVar = this.T2.a;
        if (m == 1) {
            judVar.q0.m(((TLRPC.Dialog) fv6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            judVar.q0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(fv6Var.m()), null, null);
        }
    }
}
