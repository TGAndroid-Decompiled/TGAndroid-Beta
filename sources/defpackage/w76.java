package defpackage;

import android.animation.ValueAnimator;
public final class w76 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final z76 b;
    public final y76 c;

    public w76(z76 z76Var, y76 y76Var, byte b) {
        this.a = b;
        this.b = z76Var;
        this.c = y76Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y76 y76Var = this.c;
        z76 z76Var = this.b;
        switch (b) {
            case 0:
                y76Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z76Var.invalidate();
                return;
            default:
                z76Var.getClass();
                y76Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z76Var.invalidate();
                return;
        }
    }
}
