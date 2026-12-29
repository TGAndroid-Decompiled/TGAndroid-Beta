package defpackage;

import android.animation.ValueAnimator;
public final class yf2 implements ValueAnimator.AnimatorUpdateListener {
    public boolean a = false;
    public final uoe b;
    public final float c;
    public final boolean d;
    public final ig2 e;

    public yf2(ig2 ig2Var, uoe uoeVar, float f, boolean z) {
        this.e = ig2Var;
        this.b = uoeVar;
        this.c = f;
        this.d = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ig2 ig2Var = this.e;
        ig2Var.K1 = floatValue;
        if (!this.d) {
            floatValue = 1.0f - floatValue;
        }
        this.b.setRadius(this.c * floatValue);
        if (!this.a && ig2Var.K1 > 0.5f) {
            this.a = true;
        }
    }
}
