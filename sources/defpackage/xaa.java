package defpackage;

import android.animation.ValueAnimator;
public final class xaa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final aba b;

    public xaa(aba abaVar, byte b) {
        this.a = b;
        this.b = abaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        aba abaVar = this.b;
        switch (b) {
            case 0:
                abaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                abaVar.a0.l0.invalidate();
                return;
            case 1:
                abaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                abaVar.a0.l0.invalidate();
                return;
            default:
                abaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                abaVar.a0.l0.invalidate();
                return;
        }
    }
}
