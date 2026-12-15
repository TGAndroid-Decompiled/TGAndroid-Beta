package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class wv1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xv1 b;

    public wv1(xv1 xv1Var, byte b) {
        this.a = b;
        this.b = xv1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xv1 xv1Var = this.b;
        switch (b) {
            case 0:
                xv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = xv1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                xv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = xv1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                xv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = xv1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
        }
    }
}
