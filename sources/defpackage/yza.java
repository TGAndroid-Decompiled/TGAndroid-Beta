package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yza extends bxa {
    public final e T2;

    public yza(Context context, String str, String str2, krd krdVar, e eVar) {
        super(context, null, str, false, str2, false, krdVar);
        this.T2 = eVar;
    }

    @Override
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        an.i3(new p89(this.T2, fv6Var, i, (byte) 13), 100L);
    }
}
