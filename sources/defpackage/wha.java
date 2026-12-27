package defpackage;

import android.animation.ValueAnimator;
public final class wha implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pja b;
    public final boolean c;

    public wha(pja pjaVar, boolean z, byte b) {
        this.a = b;
        this.b = pjaVar;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        pja pjaVar = this.b;
        switch (b) {
            case 0:
                nia niaVar = pjaVar.l0;
                dia diaVar = pjaVar.m0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                niaVar.setAlpha(f);
                niaVar.setTranslationY(an.M(8.0f) * floatValue);
                diaVar.setAlpha(floatValue);
                diaVar.setTranslationY(an.M(8.0f) * f);
                pjaVar.n0.setAlpha(diaVar.getAlpha() * floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                pjaVar.n0.setAlpha(pjaVar.m0.getAlpha() * floatValue2);
                return;
        }
    }
}
