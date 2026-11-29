package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class xt1 extends uz4 {
    public final zv1 m1;

    public xt1(zv1 zv1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.m1 = zv1Var;
    }

    @Override
    public final void E0() {
        zv1 zv1Var = this.m1;
        zv1Var.i6();
        UndoView undoView = zv1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        zv1Var.getMessagesController().w4(zv1Var.l6, "CONVERT_GIGAGROUP");
    }

    @Override
    public final void F0() {
        zv1 zv1Var = this.m1;
        zv1Var.getMessagesController().Q(zv1Var.getParentActivity(), zv1Var.e, zv1Var, new yc1(this, (byte) 12));
    }
}
