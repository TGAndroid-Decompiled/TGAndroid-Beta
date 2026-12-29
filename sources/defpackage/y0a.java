package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class y0a extends noa {
    public final d1a T2;

    public y0a(d1a d1aVar, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.T2 = d1aVar;
    }

    @Override
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = sp6Var.m();
        UndoView undoView = this.T2.M;
        if (m == 1) {
            undoView.m(((g0c) sp6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(sp6Var.m()), null, null);
        }
    }
}
