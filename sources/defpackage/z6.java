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
                    q7Var.r();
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
                kw1 kw1Var = (kw1) obj;
                kw1Var.i9 = null;
                kw1Var.n9 = null;
                kw1Var.m9 = null;
                kw1Var.C0.R = true;
                kw1Var.y6(false, true, 0.0f);
                ys1 ys1Var = kw1Var.a0;
                if (ys1Var != null && ys1Var.getEditField() != null) {
                    kw1Var.a0.getEditField().setAllowDrawCursor(true);
                    return;
                }
                return;
            case 3:
                bs1 bs1Var = (bs1) obj;
                bs1Var.b = null;
                kw1 kw1Var2 = bs1Var.x;
                kw1Var2.i9 = null;
                kw1Var2.n9 = null;
                kw1Var2.m9 = null;
                kw1Var2.C0.R = true;
                if (kw1Var2.j9) {
                    kw1Var2.y6(false, true, 0.0f);
                } else {
                    kw1Var2.j9 = true;
                }
                ys1 ys1Var2 = kw1Var2.a0;
                if (ys1Var2 != null && ys1Var2.getEditField() != null) {
                    kw1Var2.a0.getEditField().setAllowDrawCursor(true);
                    return;
                }
                return;
            case 4:
                h9 h9Var = (h9) obj;
                h9Var.k();
                h9Var.a = false;
                return;
            case 5:
                ((o46) obj).s1.d();
                return;
            case 6:
                ((y48) obj).i1.d();
                return;
            default:
                d4d d4dVar = (d4d) obj;
                d4dVar.getViewTreeObserver().removeOnGlobalLayoutListener(d4dVar.I);
                d4dVar.getViewTreeObserver().removeOnScrollChangedListener(d4dVar.J);
                return;
        }
    }
}
