package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yma extends yja {
    public final e Q2;

    public yma(Context context, String str, String str2, rtb rtbVar, e eVar) {
        super(context, null, str, false, str2, false, rtbVar);
        this.Q2 = eVar;
    }

    @Override
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        ol.e3(new p49(this.Q2, zl6Var, i, (byte) 9), 100L);
    }
}
