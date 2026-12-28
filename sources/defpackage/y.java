package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class y implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public y(Object obj, Object obj2, byte b) {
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
                a1 a1Var = (a1) obj;
                kf9 kf9Var = a1Var.m1;
                ym5 ym5Var = (ym5) obj2;
                if (a1Var.x2 == ym5Var && ym5Var.getParent() != null) {
                    a1Var.f1(false);
                } else if (kf9Var.getViewTreeObserver().isAlive()) {
                    kf9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                ym5 ym5Var2 = (ym5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (ym5Var2.getParent() == null) {
                    if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                        chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                    }
                } else {
                    float f2 = ChatActivityEnterView.s9;
                    chatActivityEnterView.C1(ym5Var2);
                }
                return true;
            case 2:
                ((em3) obj).a.i0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                nm.i3((vx9) obj2, 100L);
                return false;
            case 3:
                mg5 mg5Var = (mg5) obj;
                mg5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                mg5Var.h4 = null;
                mg5Var.S3.h((oe2) obj2);
                nm.a4(mg5Var.d4);
                mg5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                w99 w99Var = (w99) obj;
                u31 u31Var = w99Var.a0;
                if (u31Var != null) {
                    int[] iArr = w99.h0;
                    u31Var.getLocationInWindow(iArr);
                    float f3 = iArr[0];
                    float translationY = iArr[1] - w99Var.a0.getTranslationY();
                    u31 u31Var2 = w99Var.a0;
                    if (u31Var2.top) {
                        f = u31Var2.getTopOffset();
                    } else {
                        f = -u31Var2.getBottomOffset();
                    }
                    w99Var.a.getLocationInWindow(iArr);
                    w99Var.b0 = (w99Var.a0.a.getMeasuredWidth() / 2.0f) + (f3 - iArr[0]) + w99Var.a0.a.getLeft();
                    w99Var.c0 = (w99Var.a0.a.getMeasuredHeight() / 2.0f) + ((translationY + f) - iArr[1]) + w99Var.a0.a.getTop();
                }
                w99Var.d();
                return true;
        }
    }
}
