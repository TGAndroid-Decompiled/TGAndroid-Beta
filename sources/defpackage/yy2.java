package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class yy2 extends o8 {
    public final bz2 p;

    public yy2(bz2 bz2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = bz2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        fz2 fz2Var = this.p.a;
        fz2Var.k = null;
        fz2Var.K = false;
        if (fz2Var.R) {
            fz2Var.b();
        }
        View view = fz2Var.h;
        if (view != null) {
            if (view instanceof reb) {
                ((reb) view).setScaled(false);
            } else if (view instanceof oeb) {
                ((oeb) view).setScaled(false);
            } else if (view instanceof jz2) {
                ((jz2) view).setScaled(false);
            }
            fz2Var.h = null;
        }
    }
}
