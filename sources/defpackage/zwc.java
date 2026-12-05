package defpackage;

import android.animation.ValueAnimator;
public final class zwc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pyc b;

    public zwc(pyc pycVar, byte b) {
        this.a = b;
        this.b = pycVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pyc pycVar = this.b;
        switch (b) {
            case 0:
                pycVar.S0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                pycVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pycVar.b1();
                return;
        }
    }
}
