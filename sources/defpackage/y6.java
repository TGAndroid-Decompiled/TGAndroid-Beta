package defpackage;

import android.view.View;
import android.widget.PopupWindow;
import org.telegram.ui.o;
public final class y6 implements PopupWindow.OnDismissListener {
    public final byte a;
    public final Object b;

    public y6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                p7 p7Var = ((s7) obj).R;
                if (p7Var != null) {
                    p7Var.x0();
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
                bw1 bw1Var = (bw1) obj;
                bw1Var.i9 = null;
                bw1Var.n9 = null;
                bw1Var.m9 = null;
                bw1Var.C0.R = true;
                bw1Var.y6(false, true, 0.0f);
                ns1 ns1Var = bw1Var.a0;
                if (ns1Var != null && ns1Var.getEditField() != null) {
                    bw1Var.a0.getEditField().setAllowDrawCursor(true);
                    return;
                }
                return;
            case 3:
                qr1 qr1Var = (qr1) obj;
                qr1Var.b = null;
                bw1 bw1Var2 = qr1Var.x;
                bw1Var2.i9 = null;
                bw1Var2.n9 = null;
                bw1Var2.m9 = null;
                bw1Var2.C0.R = true;
                if (bw1Var2.j9) {
                    bw1Var2.y6(false, true, 0.0f);
                } else {
                    bw1Var2.j9 = true;
                }
                ns1 ns1Var2 = bw1Var2.a0;
                if (ns1Var2 != null && ns1Var2.getEditField() != null) {
                    bw1Var2.a0.getEditField().setAllowDrawCursor(true);
                    return;
                }
                return;
            case 4:
                g9 g9Var = (g9) obj;
                g9Var.k();
                g9Var.a = false;
                return;
            case 5:
                ((d36) obj).M1.d();
                return;
            case 6:
                ((j38) obj).C1.d();
                return;
            default:
                b3d b3dVar = (b3d) obj;
                b3dVar.getViewTreeObserver().removeOnGlobalLayoutListener(b3dVar.I);
                b3dVar.getViewTreeObserver().removeOnScrollChangedListener(b3dVar.J);
                return;
        }
    }
}
