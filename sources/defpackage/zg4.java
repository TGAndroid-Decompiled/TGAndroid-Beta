package defpackage;

import android.animation.ValueAnimator;
public final class zg4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gh4 b;

    public zg4(gh4 gh4Var, byte b) {
        this.a = b;
        this.b = gh4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gh4 gh4Var = this.b;
        switch (b) {
            case 0:
                gh4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gh4Var.invalidate();
                return;
            default:
                gh4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gh4Var.invalidate();
                return;
        }
    }
}
