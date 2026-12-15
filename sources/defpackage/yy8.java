package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class yy8 extends qna {
    public final zy8 Q2;

    public yy8(zy8 zy8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = zy8Var;
    }

    @Override
    public final void G0(ro6 ro6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        bm.g3(new bl8(this, ro6Var, i, (byte) 28), 250L);
    }
}
