package defpackage;

import android.animation.ValueAnimator;
public final class w7c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final y7c b;

    public w7c(y7c y7cVar, byte b) {
        this.a = b;
        this.b = y7cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y7c y7cVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y7cVar.a.setStyleMorphProgress(floatValue);
                y7cVar.x = floatValue;
                y7cVar.requestLayout();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y7cVar.s = floatValue2;
                y7cVar.x = floatValue2;
                y7cVar.requestLayout();
                y7cVar.invalidate();
                return;
        }
    }
}
