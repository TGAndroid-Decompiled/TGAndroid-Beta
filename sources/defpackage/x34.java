package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class x34 extends tva {
    public final h44 T2;

    public x34(h44 h44Var, Context context, String str, String str2, f6c f6cVar) {
        super(context, null, str, false, str2, false, f6cVar);
        this.T2 = h44Var;
    }

    @Override
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        cm.g3(new ir7(this, cu6Var, i, (byte) 23), 100L);
    }
}
