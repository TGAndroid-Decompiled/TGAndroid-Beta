package defpackage;

import android.animation.ValueAnimator;
public final class xf2 implements ValueAnimator.AnimatorUpdateListener {
    public boolean a = false;
    public final vle b;
    public final float c;
    public final boolean d;
    public final hg2 e;

    public xf2(hg2 hg2Var, vle vleVar, float f, boolean z) {
        this.e = hg2Var;
        this.b = vleVar;
        this.c = f;
        this.d = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        hg2 hg2Var = this.e;
        hg2Var.K1 = floatValue;
        if (!this.d) {
            floatValue = 1.0f - floatValue;
        }
        this.b.setRadius(this.c * floatValue);
        if (!this.a && hg2Var.K1 > 0.5f) {
            this.a = true;
        }
    }
}
