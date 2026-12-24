package defpackage;

import android.animation.ValueAnimator;
public final class wub implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final svb b;

    public wub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                svbVar.g1.m();
                return;
            default:
                svbVar.n0();
                return;
        }
    }
}
