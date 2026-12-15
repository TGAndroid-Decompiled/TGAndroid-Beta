package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class y04 extends qna {
    public final j14 Q2;

    public y04(j14 j14Var, Context context, String str, String str2, rxb rxbVar) {
        super(context, null, str, false, str2, false, rxbVar);
        this.Q2 = j14Var;
    }

    @Override
    public final void G0(ro6 ro6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        bm.g3(new ml7(this, ro6Var, i, (byte) 23), 100L);
    }
}
