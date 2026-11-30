package defpackage;

import android.animation.ValueAnimator;
public final class z3c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final b4c b;

    public z3c(b4c b4cVar, byte b) {
        this.a = b;
        this.b = b4cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b4c b4cVar = this.b;
        switch (b) {
            case 0:
                b4cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b4cVar.h();
                b4cVar.g();
                return;
            default:
                b4cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                b4cVar.h.invalidate();
                return;
        }
    }
}
