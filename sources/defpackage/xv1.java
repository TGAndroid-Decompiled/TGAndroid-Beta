package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class xv1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yv1 b;

    public xv1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = yv1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                yv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = yv1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                yv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = yv1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
        }
    }
}
