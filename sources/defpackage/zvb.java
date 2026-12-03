package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class zvb extends zja {
    public final bwb Q2;

    public zvb(bwb bwbVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = bwbVar;
    }

    @Override
    public final void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = bm6Var.m();
        mwb mwbVar = this.Q2.a;
        if (m == 1) {
            mwbVar.n0.m(((TLRPC.Dialog) bm6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            mwbVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(bm6Var.m()), null, null);
        }
    }
}
