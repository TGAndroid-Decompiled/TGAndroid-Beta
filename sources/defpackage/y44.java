package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class y44 extends bxa {
    public final i54 T2;

    public y44(i54 i54Var, Context context, String str, String str2, krd krdVar) {
        super(context, null, str, false, str2, false, krdVar);
        this.T2 = i54Var;
    }

    @Override
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        an.i3(new ps7(this, fv6Var, i, (byte) 23), 100L);
    }
}
