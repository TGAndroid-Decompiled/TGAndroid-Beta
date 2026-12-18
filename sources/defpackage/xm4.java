package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class xm4 extends vm4 {
    public final ym4 I;

    public xm4(ym4 ym4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.I = ym4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.I.e.y0(tL_exportedChatlistInvite);
    }
}
