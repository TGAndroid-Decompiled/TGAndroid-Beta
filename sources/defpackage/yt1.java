package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class yt1 extends j15 {
    public final bw1 i1;

    public yt1(bw1 bw1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.i1 = bw1Var;
    }

    @Override
    public final void y0() {
        bw1 bw1Var = this.i1;
        bw1Var.i6();
        UndoView undoView = bw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        bw1Var.getMessagesController().u4(bw1Var.l6, "CONVERT_GIGAGROUP");
    }

    @Override
    public final void z0() {
        bw1 bw1Var = this.i1;
        bw1Var.getMessagesController().Q(bw1Var.getParentActivity(), bw1Var.e, bw1Var, new re1(this, (byte) 10));
    }
}
