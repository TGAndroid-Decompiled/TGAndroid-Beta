package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class wu8 extends jja {
    public final xu8 Q2;

    public wu8(xu8 xu8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = xu8Var;
    }

    @Override
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        gl.e3(new yr8(this, fl6Var, i, (byte) 15), 250L);
    }
}
