package defpackage;

import android.animation.ValueAnimator;
public final class zc3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hd3 b;

    public zc3(hd3 hd3Var, xa9 xa9Var, byte b) {
        this.a = b;
        this.b = hd3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hd3 hd3Var = this.b;
        switch (b) {
            case 0:
                hd3Var.Q();
                return;
            default:
                hd3Var.M();
                return;
        }
    }
}
