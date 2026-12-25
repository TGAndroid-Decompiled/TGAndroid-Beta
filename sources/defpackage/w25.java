package defpackage;

import android.animation.ValueAnimator;
public final class w25 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bp0 b;

    public w25(bp0 bp0Var, byte b) {
        this.a = b;
        this.b = bp0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bp0 bp0Var = this.b;
        switch (b) {
            case 0:
                ((g35) bp0Var.c).invalidate();
                return;
            default:
                ((g35) bp0Var.c).invalidate();
                return;
        }
    }
}
