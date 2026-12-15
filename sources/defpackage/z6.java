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
                q7 q7Var = ((t7) obj).R;
                if (q7Var != null) {
                    q7Var.m();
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
                gw1 gw1Var = (gw1) obj;
                gw1Var.i9 = null;
                gw1Var.n9 = null;
                gw1Var.m9 = null;
                gw1Var.C0.R = true;
                gw1Var.x6(false, true, 0.0f);
                ws1 ws1Var = gw1Var.a0;
                if (ws1Var != null && ws1Var.getEditField() != null) {
                    gw1Var.a0.getEditField().setAllowDrawCursor(true);
                    return;
                }
                return;
            case 3:
                xr1 xr1Var = (xr1) obj;
                xr1Var.b = null;
                gw1 gw1Var2 = xr1Var.x;
                gw1Var2.i9 = null;
                gw1Var2.n9 = null;
                gw1Var2.m9 = null;
                gw1Var2.C0.R = true;
                if (gw1Var2.j9) {
                    gw1Var2.x6(false, true, 0.0f);
                } else {
                    gw1Var2.j9 = true;
                }
                ws1 ws1Var2 = gw1Var2.a0;
                if (ws1Var2 != null && ws1Var2.getEditField() != null) {
                    gw1Var2.a0.getEditField().setAllowDrawCursor(true);
                    return;
                }
                return;
            case 4:
                i9 i9Var = (i9) obj;
                i9Var.k();
                i9Var.a = false;
                return;
            case 5:
                ((j56) obj).t1.d();
                return;
            case 6:
                ((r58) obj).j1.d();
                return;
            default:
                w5d w5dVar = (w5d) obj;
                w5dVar.getViewTreeObserver().removeOnGlobalLayoutListener(w5dVar.I);
                w5dVar.getViewTreeObserver().removeOnScrollChangedListener(w5dVar.J);
                return;
        }
    }
}
