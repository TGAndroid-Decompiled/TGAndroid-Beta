package defpackage;

import android.animation.ValueAnimator;
public final class w8c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final y8c b;

    public w8c(y8c y8cVar, byte b) {
        this.a = b;
        this.b = y8cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y8c y8cVar = this.b;
        switch (b) {
            case 0:
                yo4 yo4Var = y8cVar.f;
                yo4Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                yo4Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                yo4Var.invalidate();
                return;
            default:
                y8cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y8cVar.h();
                return;
        }
    }
}
