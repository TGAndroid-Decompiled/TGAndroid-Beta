package defpackage;

import android.animation.ValueAnimator;
public final class xgb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ehb b;
    public final float c;
    public final float d;

    public xgb(ehb ehbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = ehbVar;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        ehb ehbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ehbVar.setScrollY((int) bm.U1(f2, 0.0f, floatValue));
                dhb dhbVar = ehbVar.b0;
                dhbVar.x = bm.U1(f, 0.0f, floatValue);
                dhbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ehbVar.setScrollY((int) bm.U1(f2, Math.min((ehbVar.getMeasuredHeight() - ehbVar.u0) - bm.M(64.0f), ehbVar.r0.getBottom() - ehbVar.getMeasuredHeight()), floatValue2));
                dhb dhbVar2 = ehbVar.b0;
                dhbVar2.x = bm.U1(f, 1.0f, floatValue2);
                dhbVar2.invalidate();
                return;
        }
    }
}
