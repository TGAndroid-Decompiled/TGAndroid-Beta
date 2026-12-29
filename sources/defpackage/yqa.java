package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yqa extends noa {
    public final e T2;

    public yqa(Context context, String str, String str2, ule uleVar, e eVar) {
        super(context, null, str, false, str2, false, uleVar);
        this.T2 = eVar;
    }

    @Override
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        nm.i3(new n19(this.T2, sp6Var, i, (byte) 11), 100L);
    }
}
