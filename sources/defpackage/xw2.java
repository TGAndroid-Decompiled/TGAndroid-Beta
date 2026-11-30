package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class xw2 extends m8 {
    public final yw2 o;

    public xw2(yw2 yw2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = yw2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        cx2 cx2Var = this.o.a;
        cx2Var.k = null;
        cx2Var.K = false;
        if (cx2Var.R) {
            cx2Var.b();
        }
    }
}
