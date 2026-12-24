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
                bi9 bi9Var = b1Var.j1;
                in5 in5Var = (in5) obj2;
                if (b1Var.u2 == in5Var && in5Var.getParent() != null) {
                    b1Var.f1(false);
                } else if (bi9Var.getViewTreeObserver().isAlive()) {
                    bi9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                in5 in5Var2 = (in5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (in5Var2.getParent() == null) {
                    if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                        chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                    }
                } else {
                    int i = ChatActivityEnterView.V7;
                    chatActivityEnterView.w1(in5Var2);
                }
                return true;
            case 2:
                ((wk3) obj).a.f0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                bm.h3((fr9) obj2, 100L);
                return false;
            case 3:
                jg5 jg5Var = (jg5) obj;
                jg5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                jg5Var.e4 = null;
                jg5Var.P3.h((af2) obj2);
                bm.Z3(jg5Var.a4);
                jg5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                ic9 ic9Var = (ic9) obj;
                i31 i31Var = ic9Var.X;
                if (i31Var != null) {
                    int[] iArr = ic9.e0;
                    i31Var.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float translationY = iArr[1] - ic9Var.X.getTranslationY();
                    i31 i31Var2 = ic9Var.X;
                    if (i31Var2.top) {
                        f = i31Var2.getTopOffset();
                    } else {
                        f = -i31Var2.getBottomOffset();
                    }
                    ic9Var.a.getLocationInWindow(iArr);
                    ic9Var.Y = (ic9Var.X.a.getMeasuredWidth() / 2.0f) + (f2 - iArr[0]) + ic9Var.X.a.getLeft();
                    ic9Var.Z = (ic9Var.X.a.getMeasuredHeight() / 2.0f) + ((translationY + f) - iArr[1]) + ic9Var.X.a.getTop();
                }
                ic9Var.d();
                return true;
        }
    }
}
