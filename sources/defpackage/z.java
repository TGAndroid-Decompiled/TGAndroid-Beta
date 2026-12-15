package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class z implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public z(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final boolean onPreDraw() {
        float f;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj;
                dg9 dg9Var = b1Var.j1;
                um5 um5Var = (um5) obj2;
                if (b1Var.u2 == um5Var && um5Var.getParent() != null) {
                    b1Var.e1(false);
                } else if (dg9Var.getViewTreeObserver().isAlive()) {
                    dg9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                um5 um5Var2 = (um5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (um5Var2.getParent() == null) {
                    if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                        chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                    }
                } else {
                    int i = ChatActivityEnterView.U7;
                    chatActivityEnterView.v1(um5Var2);
                }
                return true;
            case 2:
                ((xk3) obj).a.f0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                bm.g3((g0b) obj2, 100L);
                return false;
            case 3:
                uf5 uf5Var = (uf5) obj;
                uf5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                uf5Var.e4 = null;
                uf5Var.P3.h((af2) obj2);
                bm.Y3(uf5Var.a4);
                uf5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                ka9 ka9Var = (ka9) obj;
                l31 l31Var = ka9Var.X;
                if (l31Var != null) {
                    int[] iArr = ka9.e0;
                    l31Var.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float translationY = iArr[1] - ka9Var.X.getTranslationY();
                    l31 l31Var2 = ka9Var.X;
                    if (l31Var2.top) {
                        f = l31Var2.getTopOffset();
                    } else {
                        f = -l31Var2.getBottomOffset();
                    }
                    ka9Var.a.getLocationInWindow(iArr);
                    ka9Var.Y = (ka9Var.X.a.getMeasuredWidth() / 2.0f) + (f2 - iArr[0]) + ka9Var.X.a.getLeft();
                    ka9Var.Z = (ka9Var.X.a.getMeasuredHeight() / 2.0f) + ((translationY + f) - iArr[1]) + ka9Var.X.a.getTop();
                }
                ka9Var.d();
                return true;
        }
    }
}
