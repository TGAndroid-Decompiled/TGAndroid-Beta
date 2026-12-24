package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class xt1 extends e45 {
    public final zv1 i1;

    public xt1(zv1 zv1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.i1 = zv1Var;
    }

    @Override
    public final void A0() {
        zv1 zv1Var = this.i1;
        zv1Var.getMessagesController().Q(zv1Var.getParentActivity(), zv1Var.e, zv1Var, new bf1(this, (byte) 9));
    }

    @Override
    public final void z0() {
        zv1 zv1Var = this.i1;
        zv1Var.h6();
        UndoView undoView = zv1Var.O3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        zv1Var.getMessagesController().y4(zv1Var.m6, "CONVERT_GIGAGROUP");
    }
}
