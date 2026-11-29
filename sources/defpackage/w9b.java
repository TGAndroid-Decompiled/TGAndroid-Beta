package defpackage;

import android.animation.ValueAnimator;
public final class w9b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final eab b;
    public final float c;
    public final float d;

    public w9b(eab eabVar, float f, float f2, byte b) {
        this.a = b;
        this.b = eabVar;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        eab eabVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eabVar.setScrollY((int) hm.R1(f2, 0.0f, floatValue));
                dab dabVar = eabVar.b0;
                dabVar.x = hm.R1(f, 0.0f, floatValue);
                dabVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eabVar.setScrollY((int) hm.R1(f2, Math.min((eabVar.getMeasuredHeight() - eabVar.u0) - hm.L(64.0f), eabVar.r0.getBottom() - eabVar.getMeasuredHeight()), floatValue2));
                dab dabVar2 = eabVar.b0;
                dabVar2.x = hm.R1(f, 1.0f, floatValue2);
                dabVar2.invalidate();
                return;
        }
    }
}
