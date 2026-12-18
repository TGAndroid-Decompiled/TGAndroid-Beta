package defpackage;

import android.animation.ValueAnimator;
public final class x4c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final y4c b;

    public x4c(y4c y4cVar, byte b) {
        this.a = b;
        this.b = y4cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y4c y4cVar = this.b;
        switch (b) {
            case 0:
                y4cVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y4cVar.invalidate();
                return;
            case 1:
                y4cVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y4cVar.invalidate();
                return;
            case 2:
                y4cVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y4cVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y4cVar.s = floatValue;
                y4cVar.x = (int) ((y4cVar.h * floatValue) + 0.0f);
                y4cVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y4cVar.w = floatValue2;
                int i = y4cVar.r;
                y4cVar.y = i + ((int) Math.ceil((y4cVar.n - i) * floatValue2));
                y4cVar.invalidate();
                return;
        }
    }
}
