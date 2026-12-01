package defpackage;

import android.animation.ValueAnimator;
public final class yfb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vgb b;

    public yfb(vgb vgbVar, byte b) {
        this.a = b;
        this.b = vgbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vgb vgbVar = this.b;
        switch (b) {
            case 0:
                vgbVar.d1.m();
                return;
            default:
                vgbVar.n0();
                return;
        }
    }
}
