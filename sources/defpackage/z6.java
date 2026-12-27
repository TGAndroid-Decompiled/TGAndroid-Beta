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
                    q7Var.d();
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
                rx1 rx1Var = (rx1) obj;
                rx1Var.p9 = null;
                rx1Var.u9 = null;
                rx1Var.t9 = null;
                rx1Var.G0.R = true;
                rx1Var.F6(false, true, 0.0f);
                eu1 eu1Var = rx1Var.e0;
                if (eu1Var != null && eu1Var.getEditField() != null) {
                    rx1Var.e0.getEditField().setAllowDrawCursor(true);
                    return;
                }
                return;
            case 3:
                jt1 jt1Var = (jt1) obj;
                jt1Var.b = null;
                rx1 rx1Var2 = jt1Var.x;
                rx1Var2.p9 = null;
                rx1Var2.u9 = null;
                rx1Var2.t9 = null;
                rx1Var2.G0.R = true;
                if (rx1Var2.q9) {
                    rx1Var2.F6(false, true, 0.0f);
                } else {
                    rx1Var2.q9 = true;
                }
                eu1 eu1Var2 = rx1Var2.e0;
                if (eu1Var2 != null && eu1Var2.getEditField() != null) {
                    rx1Var2.e0.getEditField().setAllowDrawCursor(true);
                    return;
                }
                return;
            case 4:
                i9 i9Var = (i9) obj;
                i9Var.k();
                i9Var.a = false;
                return;
            case 5:
                ((rb6) obj).x1.d();
                return;
            case 6:
                ((sd8) obj).o1.d();
                return;
            default:
                e2f e2fVar = (e2f) obj;
                e2fVar.getViewTreeObserver().removeOnGlobalLayoutListener(e2fVar.L);
                e2fVar.getViewTreeObserver().removeOnScrollChangedListener(e2fVar.M);
                return;
        }
    }
}
