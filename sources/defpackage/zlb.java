package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zlb extends tva {
    public final lmb T2;

    public zlb(lmb lmbVar, Context context, String str, String str2, f6c f6cVar) {
        super(context, null, str, false, str2, false, f6cVar);
        this.T2 = lmbVar;
    }

    @Override
    public final void C() {
        super.C();
        e eVar = this.T2.E1;
        if (eVar instanceof zw1) {
            cm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((zw1) eVar).d0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        cm.g3(new e59(this, cu6Var, i, (byte) 22), 100L);
    }
}
