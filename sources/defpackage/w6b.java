package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class w6b extends xga {
    public final i7b U2;

    public w6b(i7b i7bVar, Context context, String str, String str2, kqb kqbVar) {
        super(context, null, str, false, str2, false, kqbVar);
        this.U2 = i7bVar;
    }

    @Override
    public final void H() {
        super.H();
        e eVar = this.U2.F1;
        if (eVar instanceof cv1) {
            gl.W2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((cv1) eVar).a0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        gl.e3(new i59(this, ej6Var, i, (byte) 18), 100L);
    }
}
