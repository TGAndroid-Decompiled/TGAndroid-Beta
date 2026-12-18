package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class y59 extends tva {
    public final z59 T2;

    public y59(z59 z59Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.T2 = z59Var;
    }

    @Override
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        cm.g3(new k39(this, cu6Var, i, (byte) 12), 250L);
    }
}
