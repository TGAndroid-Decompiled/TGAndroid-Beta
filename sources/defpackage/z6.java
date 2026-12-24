package defpackage;

import android.view.View;
import android.widget.PopupWindow;
import org.telegram.ui.o;
public final class z6 implements PopupWindow.OnDismissListener {
    public final byte a;
    public final Object b;

    public z6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                q7 q7Var = ((t7) obj).U;
                if (q7Var != null) {
                    q7Var.q();
                    return;
                }
                return;
            case 1:
                o oVar = (o) obj;
                View view = oVar.f;
                if (view != null) {
                    oVar.d = null;
                    view.invalidate();
                    oVar.f = null;
                    return;
                }
                return;
            case 2:
                yx1 yx1Var = (yx1) obj;
                yx1Var.o9 = null;
                yx1Var.t9 = null;
                yx1Var.s9 = null;
                yx1Var.G0.R = true;
                yx1Var.E6(false, true, 0.0f);
                lu1 lu1Var = yx1Var.e0;
                if (lu1Var != null && lu1Var.getEditField() != null) {
                    yx1Var.e0.getEditField().setAllowDrawCursor(true);
                    return;
                }
                return;
            case 3:
                pt1 pt1Var = (pt1) obj;
                pt1Var.b = null;
                yx1 yx1Var2 = pt1Var.x;
                yx1Var2.o9 = null;
                yx1Var2.t9 = null;
                yx1Var2.s9 = null;
                yx1Var2.G0.R = true;
                if (yx1Var2.p9) {
                    yx1Var2.E6(false, true, 0.0f);
                } else {
                    yx1Var2.p9 = true;
                }
                lu1 lu1Var2 = yx1Var2.e0;
                if (lu1Var2 != null && lu1Var2.getEditField() != null) {
                    yx1Var2.e0.getEditField().setAllowDrawCursor(true);
                    return;
                }
                return;
            case 4:
                i9 i9Var = (i9) obj;
                i9Var.k();
                i9Var.a = false;
                return;
            case 5:
                ((zb6) obj).x1.d();
                return;
            case 6:
                ((xd8) obj).o1.d();
                return;
            default:
                wid widVar = (wid) obj;
                widVar.getViewTreeObserver().removeOnGlobalLayoutListener(widVar.L);
                widVar.getViewTreeObserver().removeOnScrollChangedListener(widVar.M);
                return;
        }
    }
}
