package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class w14 extends erf {
    public final w34 A0;

    public w14(w34 w34Var, Context context) {
        super(context);
        this.A0 = w34Var;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.A0.f) {
            return false;
        }
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
        }
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    @Override
    public final void x(int i, boolean z) {
        boolean z2;
        w34 w34Var = this.A0;
        ry3 ry3Var = w34Var.M;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        w34Var.P(z2);
        if (i == getCurrentItem()) {
            if (i == 0) {
                w34Var.U0[1] = 0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ry3Var, ViewGroup.TRANSLATION_Y, 0.0f);
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(t43.h);
                ofFloat.start();
                w34Var.D(1, 0);
                if (ry3Var != null) {
                    ry3Var.j(0, true);
                    return;
                }
                return;
            } else if (i == 1) {
                w34Var.l0.E0(0);
                return;
            } else {
                w34Var.H0.E0(1);
                return;
            }
        }
        super.x(i, z);
    }
}
