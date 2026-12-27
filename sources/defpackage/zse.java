package defpackage;

import android.animation.ValueAnimator;
public final class zse implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ate b;

    public zse(ate ateVar, byte b) {
        this.a = b;
        this.b = ateVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ate ateVar = this.b;
        switch (b) {
            case 0:
                ateVar.getClass();
                ateVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ateVar.a(ateVar.V, ateVar.W);
                return;
            default:
                ateVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ateVar.invalidate();
                return;
        }
    }
}
