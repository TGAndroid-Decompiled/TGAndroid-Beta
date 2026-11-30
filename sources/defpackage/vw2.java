package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class vw2 extends m8 {
    public final yw2 o;

    public vw2(yw2 yw2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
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
        View view = cx2Var.h;
        if (view != null) {
            if (view instanceof s6b) {
                ((s6b) view).setScaled(false);
            } else if (view instanceof p6b) {
                ((p6b) view).setScaled(false);
            } else if (view instanceof gx2) {
                ((gx2) view).setScaled(false);
            }
            cx2Var.h = null;
        }
    }
}
