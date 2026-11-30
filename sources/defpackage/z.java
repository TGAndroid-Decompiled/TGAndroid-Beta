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
                l99 l99Var = b1Var.n1;
                jh5 jh5Var = (jh5) obj2;
                if (b1Var.y2 == jh5Var && jh5Var.getParent() != null) {
                    b1Var.k1(false);
                } else if (l99Var.getViewTreeObserver().isAlive()) {
                    l99Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                jh5 jh5Var2 = (jh5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (jh5Var2.getParent() == null) {
                    if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                        chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                    }
                } else {
                    int i = ChatActivityEnterView.X7;
                    chatActivityEnterView.w1(jh5Var2);
                }
                return true;
            case 2:
                ((li3) obj).a.f0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                gl.e3((bta) obj2, 100L);
                return false;
            case 3:
                ha5 ha5Var = (ha5) obj;
                ha5Var.J1.getViewTreeObserver().removeOnPreDrawListener(this);
                ha5Var.i4 = null;
                ha5Var.T3.h((ed2) obj2);
                gl.W3(ha5Var.e4);
                ha5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                q39 q39Var = (q39) obj;
                d21 d21Var = q39Var.X;
                if (d21Var != null) {
                    int[] iArr = q39.e0;
                    d21Var.getLocationInWindow(iArr);
                    float f2 = iArr[0];
                    float translationY = iArr[1] - q39Var.X.getTranslationY();
                    d21 d21Var2 = q39Var.X;
                    if (d21Var2.top) {
                        f = d21Var2.getTopOffset();
                    } else {
                        f = -d21Var2.getBottomOffset();
                    }
                    q39Var.a.getLocationInWindow(iArr);
                    q39Var.Y = (q39Var.X.a.getMeasuredWidth() / 2.0f) + (f2 - iArr[0]) + q39Var.X.a.getLeft();
                    q39Var.Z = (q39Var.X.a.getMeasuredHeight() / 2.0f) + ((translationY + f) - iArr[1]) + q39Var.X.a.getTop();
                }
                q39Var.d();
                return true;
        }
    }
}
