package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class zs1 extends yy4 {
    public final cv1 m1;

    public zs1(cv1 cv1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.m1 = cv1Var;
    }

    @Override
    public final void E0() {
        cv1 cv1Var = this.m1;
        cv1Var.h6();
        UndoView undoView = cv1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        cv1Var.getMessagesController().v4(cv1Var.l6, "CONVERT_GIGAGROUP");
    }

    @Override
    public final void F0() {
        cv1 cv1Var = this.m1;
        cv1Var.getMessagesController().Q(cv1Var.getParentActivity(), cv1Var.e, cv1Var, new td1(this, (byte) 10));
    }
}
