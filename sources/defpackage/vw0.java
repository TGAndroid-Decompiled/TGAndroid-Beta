package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;
public final class vw0 implements ValueAnimator.AnimatorUpdateListener {
    public final boolean a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final ix0 f;

    public vw0(ix0 ix0Var, boolean z, float f, float f2, float f3, float f4) {
        this.f = ix0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ix0 ix0Var = this.f;
        ax0 ax0Var = ix0Var.E;
        fx0 fx0Var = ix0Var.Y;
        zw0 zw0Var = ix0Var.x;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ix0Var.i0 = floatValue;
        if (!this.a) {
            floatValue = 1.0f - floatValue;
        }
        ix0Var.h0 = floatValue;
        fx0Var.setAlpha(1.0f - floatValue);
        fx0Var.setTranslationY((-a.getCurrentActionBarHeight()) * ix0Var.h0);
        float f = this.b;
        float f2 = ix0Var.i0;
        float f3 = this.c;
        zw0Var.setTranslationY(gl.S1(f, f3, f2));
        zw0Var.setTranslationX(gl.S1(this.d, 0.0f, ix0Var.i0));
        ix0Var.n0.setTranslationX(gl.S1(this.e, 0.0f, ix0Var.i0));
        ix0Var.o0.setAlpha(ix0Var.h0);
        ix0Var.f.invalidate();
        ax0Var.setViewPortHeightOffset(zw0Var.getTranslationY() - f3);
        ax0Var.l(false, false);
        ix0Var.H();
    }
}
