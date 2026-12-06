package defpackage;

import android.animation.ValueAnimator;
public final class wd3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ee3 b;

    public wd3(ee3 ee3Var, ef9 ef9Var, byte b) {
        this.a = b;
        this.b = ee3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ee3 ee3Var = this.b;
        switch (b) {
            case 0:
                ee3Var.Q();
                return;
            default:
                ee3Var.M();
                return;
        }
    }
}
