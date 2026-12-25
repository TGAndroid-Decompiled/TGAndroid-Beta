package defpackage;

import android.animation.ValueAnimator;
public final class xtb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final uub b;

    public xtb(uub uubVar, byte b) {
        this.a = b;
        this.b = uubVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uub uubVar = this.b;
        switch (b) {
            case 0:
                uubVar.g1.m();
                return;
            default:
                uubVar.n0();
                return;
        }
    }
}
