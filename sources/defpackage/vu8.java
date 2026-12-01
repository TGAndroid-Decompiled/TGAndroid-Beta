package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class vu8 extends ija {
    public final wu8 Q2;

    public vu8(wu8 wu8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = wu8Var;
    }

    @Override
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        gl.e3(new is8(this, gl6Var, i, (byte) 14), 250L);
    }
}
