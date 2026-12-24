package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wnb extends jxa {
    public final iob T2;

    public wnb(iob iobVar, Context context, String str, String str2, h8c h8cVar) {
        super(context, null, str, false, str2, false, h8cVar);
        this.T2 = iobVar;
    }

    @Override
    public final void D() {
        super.D();
        e eVar = this.T2.E1;
        if (eVar instanceof yx1) {
            cn.Z2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((yx1) eVar).e0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        cn.h3(new s89(this, mv6Var, i, (byte) 21), 100L);
    }
}
