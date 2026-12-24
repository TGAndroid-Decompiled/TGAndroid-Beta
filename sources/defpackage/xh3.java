package defpackage;

import android.animation.ValueAnimator;
public final class xh3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ii3 b;

    public xh3(ii3 ii3Var, byte b) {
        this.a = b;
        this.b = ii3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ii3 ii3Var = this.b;
        switch (b) {
            case 0:
                ii3Var.V3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ii3Var.invalidate();
                return;
            case 1:
                ii3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ii3Var.invalidate();
                return;
            default:
                ii3Var.y4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ii3Var.invalidate();
                return;
        }
    }
}
