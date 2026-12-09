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
                hf9 hf9Var = b1Var.j1;
                yl5 yl5Var = (yl5) obj2;
                if (b1Var.u2 == yl5Var && yl5Var.getParent() != null) {
                    b1Var.e1(false);
                } else if (hf9Var.getViewTreeObserver().isAlive()) {
                    hf9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                yl5 yl5Var2 = (yl5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (yl5Var2.getParent() == null) {
                    if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                        chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                    }
                } else {
                    int i = ChatActivityEnterView.W7;
                    chatActivityEnterView.v1(yl5Var2);
                }
                return true;
            case 2:
                ((kk3) obj).a.f0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                bm.g3((zya) obj2, 100L);
                return false;
            case 3:
                xe5 xe5Var = (xe5) obj;
                xe5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                xe5Var.e4 = null;
                xe5Var.P3.h((ve2) obj2);
                bm.Y3(xe5Var.a4);
                xe5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                p99 p99Var = (p99) obj;
                l31 l31Var = p99Var.X;
                if (l31Var != null) {
                    int[] iArr = p99.e0;
                    l31Var.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float translationY = iArr[1] - p99Var.X.getTranslationY();
                    l31 l31Var2 = p99Var.X;
                    if (l31Var2.top) {
                        f = l31Var2.getTopOffset();
                    } else {
                        f = -l31Var2.getBottomOffset();
                    }
                    p99Var.a.getLocationInWindow(iArr);
                    p99Var.Y = (p99Var.X.a.getMeasuredWidth() / 2.0f) + (f2 - iArr[0]) + p99Var.X.a.getLeft();
                    p99Var.Z = (p99Var.X.a.getMeasuredHeight() / 2.0f) + ((translationY + f) - iArr[1]) + p99Var.X.a.getTop();
                }
                p99Var.d();
                return true;
        }
    }
}
