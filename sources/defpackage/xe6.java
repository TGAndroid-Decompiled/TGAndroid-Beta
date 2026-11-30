package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class xe6 extends m8 {
    public final df6 o;

    public xe6(df6 df6Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = df6Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        this.o.P0 = null;
    }
}
