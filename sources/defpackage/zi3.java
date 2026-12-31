package defpackage;

import android.animation.ValueAnimator;
public final class zi3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jl3 b;
    public final float c;

    public zi3(jl3 jl3Var, float f, byte b) {
        this.a = b;
        this.b = jl3Var;
        this.c = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        jl3 jl3Var = this.b;
        switch (b) {
            case 0:
                jl3Var.n4(f, valueAnimator);
                return;
            default:
                jl3Var.b4(f, valueAnimator);
                return;
        }
    }
}
