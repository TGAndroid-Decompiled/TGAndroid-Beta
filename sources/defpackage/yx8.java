package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class yx8 extends gma {
    public final zx8 Q2;

    public yx8(zx8 zx8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = zx8Var;
    }

    @Override
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        am.g3(new bk8(this, vn6Var, i, (byte) 28), 250L);
    }
}
