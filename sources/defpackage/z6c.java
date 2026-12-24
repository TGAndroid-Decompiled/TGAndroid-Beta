package defpackage;

import android.animation.ValueAnimator;
public final class z6c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final a7c b;

    public z6c(a7c a7cVar, byte b) {
        this.a = b;
        this.b = a7cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        a7c a7cVar = this.b;
        switch (b) {
            case 0:
                a7cVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a7cVar.invalidate();
                return;
            case 1:
                a7cVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a7cVar.invalidate();
                return;
            case 2:
                a7cVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a7cVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a7cVar.s = floatValue;
                a7cVar.x = (int) ((a7cVar.h * floatValue) + 0.0f);
                a7cVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a7cVar.w = floatValue2;
                int i = a7cVar.r;
                a7cVar.y = i + ((int) Math.ceil((a7cVar.n - i) * floatValue2));
                a7cVar.invalidate();
                return;
        }
    }
}
