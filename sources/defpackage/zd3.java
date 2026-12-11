package defpackage;

import android.animation.ValueAnimator;
public final class zd3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final he3 b;

    public zd3(he3 he3Var, zf9 zf9Var, byte b) {
        this.a = b;
        this.b = he3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        he3 he3Var = this.b;
        switch (b) {
            case 0:
                he3Var.Q();
                return;
            default:
                he3Var.M();
                return;
        }
    }
}
