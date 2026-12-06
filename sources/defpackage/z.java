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
                ce9 ce9Var = b1Var.j1;
                uk5 uk5Var = (uk5) obj2;
                if (b1Var.u2 == uk5Var && uk5Var.getParent() != null) {
                    b1Var.e1(false);
                } else if (ce9Var.getViewTreeObserver().isAlive()) {
                    ce9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                uk5 uk5Var2 = (uk5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (uk5Var2.getParent() == null) {
                    if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                        chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                    }
                } else {
                    int i = ChatActivityEnterView.W7;
                    chatActivityEnterView.v1(uk5Var2);
                }
                return true;
            case 2:
                ((gk3) obj).a.f0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                ul.f3((dya) obj2, 100L);
                return false;
            case 3:
                td5 td5Var = (td5) obj;
                td5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                td5Var.e4 = null;
                td5Var.P3.h((re2) obj2);
                ul.X3(td5Var.a4);
                td5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                k89 k89Var = (k89) obj;
                g31 g31Var = k89Var.X;
                if (g31Var != null) {
                    int[] iArr = k89.e0;
                    g31Var.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float translationY = iArr[1] - k89Var.X.getTranslationY();
                    g31 g31Var2 = k89Var.X;
                    if (g31Var2.top) {
                        f = g31Var2.getTopOffset();
                    } else {
                        f = -g31Var2.getBottomOffset();
                    }
                    k89Var.a.getLocationInWindow(iArr);
                    k89Var.Y = (k89Var.X.a.getMeasuredWidth() / 2.0f) + (f2 - iArr[0]) + k89Var.X.a.getLeft();
                    k89Var.Z = (k89Var.X.a.getMeasuredHeight() / 2.0f) + ((translationY + f) - iArr[1]) + k89Var.X.a.getTop();
                }
                k89Var.d();
                return true;
        }
    }
}
