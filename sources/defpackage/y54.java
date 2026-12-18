package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class y54 extends z2d {
    public final i84 A0;

    public y54(i84 i84Var, Context context) {
        super(context);
        this.A0 = i84Var;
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
        i84 i84Var = this.A0;
        o64 o64Var = i84Var.M;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        i84Var.Q(z2);
        if (i == getCurrentItem()) {
            if (i == 0) {
                i84Var.U0[1] = 0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(o64Var, ViewGroup.TRANSLATION_Y, 0.0f);
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(i83.h);
                ofFloat.start();
                i84Var.D(1, 0);
                if (o64Var != null) {
                    o64Var.j(0, true);
                    return;
                }
                return;
            } else if (i == 1) {
                i84Var.l0.E0(0);
                return;
            } else {
                i84Var.H0.E0(1);
                return;
            }
        }
        super.x(i, z);
    }
}
