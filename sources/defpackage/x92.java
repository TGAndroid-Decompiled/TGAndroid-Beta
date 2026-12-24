package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class x92 extends o8 {
    public final z92 p;

    public x92(z92 z92Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = z92Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        zv1 zv1Var = this.p.H;
        if (zv1Var != null) {
            zv1Var.x6(false, true, 0.0f);
        }
    }
}
