package defpackage;

import android.animation.ValueAnimator;
public final class xkb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ulb b;

    public xkb(ulb ulbVar, byte b) {
        this.a = b;
        this.b = ulbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                ulbVar.d1.m();
                return;
            default:
                ulbVar.n0();
                return;
        }
    }
}
