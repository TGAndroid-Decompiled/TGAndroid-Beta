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
                td9 td9Var = b1Var.j1;
                ok5 ok5Var = (ok5) obj2;
                if (b1Var.u2 == ok5Var && ok5Var.getParent() != null) {
                    b1Var.e1(false);
                } else if (td9Var.getViewTreeObserver().isAlive()) {
                    td9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                ok5 ok5Var2 = (ok5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (ok5Var2.getParent() == null) {
                    if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                        chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                    }
                } else {
                    int i = ChatActivityEnterView.Y7;
                    chatActivityEnterView.v1(ok5Var2);
                }
                return true;
            case 2:
                ((ak3) obj).a.f0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                pl.f3((uxa) obj2, 100L);
                return false;
            case 3:
                nd5 nd5Var = (nd5) obj;
                nd5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                nd5Var.e4 = null;
                nd5Var.P3.h((me2) obj2);
                pl.X3(nd5Var.a4);
                nd5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                b89 b89Var = (b89) obj;
                b31 b31Var = b89Var.X;
                if (b31Var != null) {
                    int[] iArr = b89.e0;
                    b31Var.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float translationY = iArr[1] - b89Var.X.getTranslationY();
                    b31 b31Var2 = b89Var.X;
                    if (b31Var2.top) {
                        f = b31Var2.getTopOffset();
                    } else {
                        f = -b31Var2.getBottomOffset();
                    }
                    b89Var.a.getLocationInWindow(iArr);
                    b89Var.Y = (b89Var.X.a.getMeasuredWidth() / 2.0f) + (f2 - iArr[0]) + b89Var.X.a.getLeft();
                    b89Var.Z = (b89Var.X.a.getMeasuredHeight() / 2.0f) + ((translationY + f) - iArr[1]) + b89Var.X.a.getTop();
                }
                b89Var.d();
                return true;
        }
    }
}
