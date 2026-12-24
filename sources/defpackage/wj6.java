package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class wj6 extends o8 {
    public final ck6 p;

    public wj6(ck6 ck6Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = ck6Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        this.p.P0 = null;
    }
}
