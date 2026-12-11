package defpackage;

import android.animation.ValueAnimator;
public final class whb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xhb b;

    public whb(xhb xhbVar, byte b) {
        this.a = b;
        this.b = xhbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xhb xhbVar = this.b;
        switch (b) {
            case 0:
                xhbVar.b(valueAnimator);
                return;
            default:
                xhbVar.getClass();
                xhbVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
