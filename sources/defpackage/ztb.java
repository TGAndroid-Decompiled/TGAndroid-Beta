package defpackage;

import android.animation.ValueAnimator;
public final class ztb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final aub b;

    public ztb(aub aubVar, byte b) {
        this.a = b;
        this.b = aubVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        aub aubVar = this.b;
        switch (b) {
            case 0:
                aubVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aubVar.invalidate();
                return;
            case 1:
                aubVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aubVar.invalidate();
                return;
            case 2:
                aubVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aubVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aubVar.s = floatValue;
                aubVar.x = (int) ((aubVar.h * floatValue) + 0.0f);
                aubVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aubVar.w = floatValue2;
                int i = aubVar.r;
                aubVar.y = i + ((int) Math.ceil((aubVar.n - i) * floatValue2));
                aubVar.invalidate();
                return;
        }
    }
}
