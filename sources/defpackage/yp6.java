package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class yp6 extends o8 {
    public final eq6 p;

    public yp6(eq6 eq6Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = eq6Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        this.p.S0 = null;
    }
}
