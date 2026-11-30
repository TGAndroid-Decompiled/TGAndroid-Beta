package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yja extends xga {
    public final e U2;

    public yja(Context context, String str, String str2, kqb kqbVar, e eVar) {
        super(context, null, str, false, str2, false, kqbVar);
        this.U2 = eVar;
    }

    @Override
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        gl.e3(new i59(this.U2, ej6Var, i, (byte) 8), 100L);
    }
}
