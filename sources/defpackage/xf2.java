package defpackage;

import android.animation.ValueAnimator;
public final class xf2 implements ValueAnimator.AnimatorUpdateListener {
    public boolean a = false;
    public final nyb b;
    public final float c;
    public final boolean d;
    public final jg2 e;

    public xf2(jg2 jg2Var, nyb nybVar, float f, boolean z) {
        this.e = jg2Var;
        this.b = nybVar;
        this.c = f;
        this.d = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        jg2 jg2Var = this.e;
        jg2Var.H1 = floatValue;
        if (!this.d) {
            floatValue = 1.0f - floatValue;
        }
        this.b.setRadius(this.c * floatValue);
        if (!this.a && jg2Var.H1 > 0.5f) {
            this.a = true;
        }
    }
}
