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
                gg9 gg9Var = b1Var.j1;
                xm5 xm5Var = (xm5) obj2;
                if (b1Var.u2 == xm5Var && xm5Var.getParent() != null) {
                    b1Var.e1(false);
                } else if (gg9Var.getViewTreeObserver().isAlive()) {
                    gg9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                xm5 xm5Var2 = (xm5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (xm5Var2.getParent() == null) {
                    if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                        chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                    }
                } else {
                    int i = ChatActivityEnterView.U7;
                    chatActivityEnterView.v1(xm5Var2);
                }
                return true;
            case 2:
                ((xk3) obj).a.f0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                bm.g3((j0b) obj2, 100L);
                return false;
            case 3:
                xf5 xf5Var = (xf5) obj;
                xf5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                xf5Var.e4 = null;
                xf5Var.P3.h((af2) obj2);
                bm.Y3(xf5Var.a4);
                xf5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                na9 na9Var = (na9) obj;
                l31 l31Var = na9Var.X;
                if (l31Var != null) {
                    int[] iArr = na9.e0;
                    l31Var.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float translationY = iArr[1] - na9Var.X.getTranslationY();
                    l31 l31Var2 = na9Var.X;
                    if (l31Var2.top) {
                        f = l31Var2.getTopOffset();
                    } else {
                        f = -l31Var2.getBottomOffset();
                    }
                    na9Var.a.getLocationInWindow(iArr);
                    na9Var.Y = (na9Var.X.a.getMeasuredWidth() / 2.0f) + (f2 - iArr[0]) + na9Var.X.a.getLeft();
                    na9Var.Z = (na9Var.X.a.getMeasuredHeight() / 2.0f) + ((translationY + f) - iArr[1]) + na9Var.X.a.getTop();
                }
                na9Var.d();
                return true;
        }
    }
}
