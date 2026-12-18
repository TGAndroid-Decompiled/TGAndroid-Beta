package defpackage;

import android.animation.ValueAnimator;
public final class xjc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zjc b;

    public xjc(zjc zjcVar, byte b) {
        this.a = b;
        this.b = zjcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zjc zjcVar = this.b;
        switch (b) {
            case 0:
                dt1 dt1Var = zjcVar.f;
                dt1Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                dt1Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                dt1Var.invalidate();
                return;
            default:
                zjcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zjcVar.h();
                return;
        }
    }
}
