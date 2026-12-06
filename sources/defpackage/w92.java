package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class w92 extends o8 {
    public final y92 p;

    public w92(y92 y92Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = y92Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        gw1 gw1Var = this.p.H;
        if (gw1Var != null) {
            gw1Var.y6(false, true, 0.0f);
        }
    }
}
