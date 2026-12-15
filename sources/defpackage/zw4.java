package defpackage;

import android.animation.ValueAnimator;
public final class zw4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final Object e;

    public zw4(Object obj, float f, float f2, float f3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = f;
        this.c = f2;
        this.d = f3;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        float f3 = this.b;
        Object obj = this.e;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ww4 ww4Var = ((gx4) obj).b;
                ww4Var.d = f3 * floatValue;
                ww4Var.e = f2 * floatValue;
                ww4Var.i = floatValue * f;
                return;
            case 1:
                wh5 wh5Var = (wh5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wh5Var.z0 = io4.z(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                wh5Var.s0 = f2 * floatValue2;
                wh5Var.t0 = f * floatValue2;
                wh5Var.invalidate();
                return;
            default:
                wuc wucVar = (wuc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wucVar.f1 = io4.z(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                wucVar.Y0 = f2 * floatValue3;
                wucVar.Z0 = f * floatValue3;
                wucVar.s.invalidate();
                return;
        }
    }
}
