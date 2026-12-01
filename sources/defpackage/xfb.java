package defpackage;

import android.animation.ValueAnimator;
public final class xfb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ugb b;

    public xfb(ugb ugbVar, byte b) {
        this.a = b;
        this.b = ugbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ugb ugbVar = this.b;
        switch (b) {
            case 0:
                ugbVar.d1.m();
                return;
            default:
                ugbVar.n0();
                return;
        }
    }
}
