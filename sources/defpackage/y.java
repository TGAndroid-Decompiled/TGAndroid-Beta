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
                un9 un9Var = a1Var.m1;
                ss5 ss5Var = (ss5) obj2;
                if (a1Var.x2 == ss5Var && ss5Var.getParent() != null) {
                    a1Var.f1(false);
                } else if (un9Var.getViewTreeObserver().isAlive()) {
                    un9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            case 1:
                ss5 ss5Var2 = (ss5) obj2;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (ss5Var2.getParent() == null) {
                    if (chatActivityEnterView.getViewTreeObserver().isAlive()) {
                        chatActivityEnterView.getViewTreeObserver().removeOnPreDrawListener(this);
                    }
                } else {
                    float f2 = ChatActivityEnterView.s9;
                    chatActivityEnterView.C1(ss5Var2);
                }
                return true;
            case 2:
                ((no3) obj).a.i0[0].a.getViewTreeObserver().removeOnPreDrawListener(this);
                cn.h3((t5a) obj2, 100L);
                return false;
            case 3:
                ul5 ul5Var = (ul5) obj;
                ul5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                ul5Var.h4 = null;
                ul5Var.S3.h((eh2) obj2);
                cn.Z3(ul5Var.d4);
                ul5Var.b.requestLayout();
                return false;
            default:
                ((ViewTreeObserver) obj2).removeOnPreDrawListener(this);
                ci9 ci9Var = (ci9) obj;
                b51 b51Var = ci9Var.a0;
                if (b51Var != null) {
                    int[] iArr = ci9.h0;
                    b51Var.getLocationInWindow(iArr);
                    float f3 = iArr[0];
                    float translationY = iArr[1] - ci9Var.a0.getTranslationY();
                    b51 b51Var2 = ci9Var.a0;
                    if (b51Var2.top) {
                        f = b51Var2.getTopOffset();
                    } else {
                        f = -b51Var2.getBottomOffset();
                    }
                    ci9Var.a.getLocationInWindow(iArr);
                    ci9Var.b0 = (ci9Var.a0.a.getMeasuredWidth() / 2.0f) + (f3 - iArr[0]) + ci9Var.a0.a.getLeft();
                    ci9Var.c0 = (ci9Var.a0.a.getMeasuredHeight() / 2.0f) + ((translationY + f) - iArr[1]) + ci9Var.a0.a.getTop();
                }
                ci9Var.d();
                return true;
        }
    }
}
