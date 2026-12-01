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
                ub9 ub9Var = b1Var.j1;
                kj5 kj5Var = (kj5) obj2;
                if (b1Var.u2 == kj5Var && kj5Var.getParent() != null) {
                    b1Var.e1(false);
                } else if (ub9Var.getViewTreeObserver().isAlive()) {
                    ub9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                kj5 kj5Var2 = (kj5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (kj5Var2.getParent() == null) {
                    if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                        chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                    }
                } else {
                    int i = ChatActivityEnterView.X7;
                    chatActivityEnterView.w1(kj5Var2);
                }
                return true;
            case 2:
                ((hj3) obj).a.f0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                gl.e3((ova) obj2, 100L);
                return false;
            case 3:
                jc5 jc5Var = (jc5) obj;
                jc5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                jc5Var.e4 = null;
                jc5Var.P3.h((zd2) obj2);
                gl.W3(jc5Var.a4);
                jc5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                a69 a69Var = (a69) obj;
                o21 o21Var = a69Var.X;
                if (o21Var != null) {
                    int[] iArr = a69.e0;
                    o21Var.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float translationY = iArr[1] - a69Var.X.getTranslationY();
                    o21 o21Var2 = a69Var.X;
                    if (o21Var2.top) {
                        f = o21Var2.getTopOffset();
                    } else {
                        f = -o21Var2.getBottomOffset();
                    }
                    a69Var.a.getLocationInWindow(iArr);
                    a69Var.Y = (a69Var.X.a.getMeasuredWidth() / 2.0f) + (f2 - iArr[0]) + a69Var.X.a.getLeft();
                    a69Var.Z = (a69Var.X.a.getMeasuredHeight() / 2.0f) + ((translationY + f) - iArr[1]) + a69Var.X.a.getTop();
                }
                a69Var.d();
                return true;
        }
    }
}
