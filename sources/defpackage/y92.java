package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class y92 extends o8 {
    public final aa2 p;

    public y92(aa2 aa2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = aa2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        hw1 hw1Var = this.p.H;
        if (hw1Var != null) {
            hw1Var.z6(false, true, 0.0f);
        }
    }
}
