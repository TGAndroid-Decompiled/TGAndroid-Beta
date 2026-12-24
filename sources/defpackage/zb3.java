package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class zb3 extends tpa {
    public final ac3 Q2;

    public zb3(ac3 ac3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = ac3Var;
    }

    @Override
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        bm.h3(new qy2(this, kp6Var, i), 250L);
    }
}
