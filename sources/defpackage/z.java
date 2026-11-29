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
                u99 u99Var = b1Var.n1;
                ei5 ei5Var = (ei5) obj2;
                if (b1Var.y2 == ei5Var && ei5Var.getParent() != null) {
                    b1Var.k1(false);
                } else if (u99Var.getViewTreeObserver().isAlive()) {
                    u99Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                ei5 ei5Var2 = (ei5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (ei5Var2.getParent() == null) {
                    if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                        chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                    }
                } else {
                    int i = ChatActivityEnterView.f8;
                    chatActivityEnterView.y1(ei5Var2);
                }
                return true;
            case 2:
                ((jj3) obj).a.f0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                hm.d3((kta) obj2, 100L);
                return false;
            case 3:
                db5 db5Var = (db5) obj;
                db5Var.J1.getViewTreeObserver().removeOnPreDrawListener(this);
                db5Var.i4 = null;
                db5Var.T3.h((ce2) obj2);
                hm.V3(db5Var.e4);
                db5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                x39 x39Var = (x39) obj;
                c31 c31Var = x39Var.X;
                if (c31Var != null) {
                    int[] iArr = x39.e0;
                    c31Var.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float translationY = iArr[1] - x39Var.X.getTranslationY();
                    c31 c31Var2 = x39Var.X;
                    if (c31Var2.top) {
                        f = c31Var2.getTopOffset();
                    } else {
                        f = -c31Var2.getBottomOffset();
                    }
                    x39Var.a.getLocationInWindow(iArr);
                    x39Var.Y = (x39Var.X.a.getMeasuredWidth() / 2.0f) + (f2 - iArr[0]) + x39Var.X.a.getLeft();
                    x39Var.Z = (x39Var.X.a.getMeasuredHeight() / 2.0f) + ((translationY + f) - iArr[1]) + x39Var.X.a.getTop();
                }
                x39Var.d();
                return true;
        }
    }
}
