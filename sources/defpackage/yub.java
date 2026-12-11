package defpackage;

import android.animation.ValueAnimator;
public final class yub implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zub b;

    public yub(zub zubVar, byte b) {
        this.a = b;
        this.b = zubVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zub zubVar = this.b;
        switch (b) {
            case 0:
                zubVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zubVar.invalidate();
                return;
            case 1:
                zubVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zubVar.invalidate();
                return;
            case 2:
                zubVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zubVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zubVar.s = floatValue;
                zubVar.x = (int) ((zubVar.h * floatValue) + 0.0f);
                zubVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zubVar.w = floatValue2;
                int i = zubVar.r;
                zubVar.y = i + ((int) Math.ceil((zubVar.n - i) * floatValue2));
                zubVar.invalidate();
                return;
        }
    }
}
