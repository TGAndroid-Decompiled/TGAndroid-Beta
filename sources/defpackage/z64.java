package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class z64 extends poe {
    public final j94 A0;

    public z64(j94 j94Var, Context context) {
        super(context);
        this.A0 = j94Var;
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
        j94 j94Var = this.A0;
        p74 p74Var = j94Var.M;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        j94Var.Q(z2);
        if (i == getCurrentItem()) {
            if (i == 0) {
                j94Var.U0[1] = 0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(p74Var, ViewGroup.TRANSLATION_Y, 0.0f);
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(d93.h);
                ofFloat.start();
                j94Var.D(1, 0);
                if (p74Var != null) {
                    p74Var.j(0, true);
                    return;
                }
                return;
            } else if (i == 1) {
                j94Var.l0.E0(0);
                return;
            } else {
                j94Var.H0.E0(1);
                return;
            }
        }
        super.x(i, z);
    }
}
