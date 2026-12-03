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
                lc9 lc9Var = b1Var.j1;
                ek5 ek5Var = (ek5) obj2;
                if (b1Var.u2 == ek5Var && ek5Var.getParent() != null) {
                    b1Var.e1(false);
                } else if (lc9Var.getViewTreeObserver().isAlive()) {
                    lc9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                ek5 ek5Var2 = (ek5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (ek5Var2.getParent() == null) {
                    if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                        chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                    }
                } else {
                    int i = ChatActivityEnterView.Y7;
                    chatActivityEnterView.w1(ek5Var2);
                }
                return true;
            case 2:
                ((ak3) obj).a.f0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                ol.e3((gwa) obj2, 100L);
                return false;
            case 3:
                dd5 dd5Var = (dd5) obj;
                dd5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                dd5Var.e4 = null;
                dd5Var.P3.h((me2) obj2);
                ol.W3(dd5Var.a4);
                dd5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                r69 r69Var = (r69) obj;
                a31 a31Var = r69Var.X;
                if (a31Var != null) {
                    int[] iArr = r69.e0;
                    a31Var.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float translationY = iArr[1] - r69Var.X.getTranslationY();
                    a31 a31Var2 = r69Var.X;
                    if (a31Var2.top) {
                        f = a31Var2.getTopOffset();
                    } else {
                        f = -a31Var2.getBottomOffset();
                    }
                    r69Var.a.getLocationInWindow(iArr);
                    r69Var.Y = (r69Var.X.a.getMeasuredWidth() / 2.0f) + (f2 - iArr[0]) + r69Var.X.a.getLeft();
                    r69Var.Z = (r69Var.X.a.getMeasuredHeight() / 2.0f) + ((translationY + f) - iArr[1]) + r69Var.X.a.getTop();
                }
                r69Var.d();
                return true;
        }
    }
}
