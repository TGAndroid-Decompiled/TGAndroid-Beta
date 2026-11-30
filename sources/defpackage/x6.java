package defpackage;

import android.view.View;
import android.widget.PopupWindow;
import org.telegram.ui.o;
public final class x6 implements PopupWindow.OnDismissListener {
    public final byte a;
    public final Object b;

    public x6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o7 o7Var = ((r7) obj).R;
                if (o7Var != null) {
                    o7Var.A();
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
                cv1 cv1Var = (cv1) obj;
                cv1Var.h9 = null;
                cv1Var.m9 = null;
                cv1Var.l9 = null;
                cv1Var.C0.R = true;
                cv1Var.x6(false, true, 0.0f);
                pr1 pr1Var = cv1Var.a0;
                if (pr1Var != null && pr1Var.getEditField() != null) {
                    cv1Var.a0.getEditField().setAllowDrawCursor(true);
                    return;
                }
                return;
            case 3:
                rq1 rq1Var = (rq1) obj;
                rq1Var.b = null;
                cv1 cv1Var2 = rq1Var.x;
                cv1Var2.h9 = null;
                cv1Var2.m9 = null;
                cv1Var2.l9 = null;
                cv1Var2.C0.R = true;
                if (cv1Var2.i9) {
                    cv1Var2.x6(false, true, 0.0f);
                } else {
                    cv1Var2.i9 = true;
                }
                pr1 pr1Var2 = cv1Var2.a0;
                if (pr1Var2 != null && pr1Var2.getEditField() != null) {
                    cv1Var2.a0.getEditField().setAllowDrawCursor(true);
                    return;
                }
                return;
            case 4:
                f9 f9Var = (f9) obj;
                f9Var.k();
                f9Var.a = false;
                return;
            case 5:
                ((yz5) obj).C1.d();
                return;
            case 6:
                ((az7) obj).s1.d();
                return;
            default:
                uxc uxcVar = (uxc) obj;
                uxcVar.getViewTreeObserver().removeOnGlobalLayoutListener(uxcVar.I);
                uxcVar.getViewTreeObserver().removeOnScrollChangedListener(uxcVar.J);
                return;
        }
    }
}
