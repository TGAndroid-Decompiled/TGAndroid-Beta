package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class wu1 extends x75 {
    public final zw1 l1;

    public wu1(zw1 zw1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.l1 = zw1Var;
    }

    @Override
    public final void x0() {
        zw1 zw1Var = this.l1;
        zw1Var.o6();
        UndoView undoView = zw1Var.Q3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        zw1Var.getMessagesController().w4(zw1Var.o6, "CONVERT_GIGAGROUP");
    }

    @Override
    public final void y0() {
        zw1 zw1Var = this.l1;
        zw1Var.getMessagesController().Q(zw1Var.getParentActivity(), zw1Var.e, zw1Var, new wf1(this, (byte) 9));
    }
}
