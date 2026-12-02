package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zma extends zja {
    public final e Q2;

    public zma(Context context, String str, String str2, stb stbVar, e eVar) {
        super(context, null, str, false, str2, false, stbVar);
        this.Q2 = eVar;
    }

    @Override
    public final void G0(am6 am6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        ol.e3(new q49(this.Q2, am6Var, i, (byte) 9), 100L);
    }
}
