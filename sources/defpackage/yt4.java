package defpackage;

import android.animation.ValueAnimator;
public final class yt4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final Object e;

    public yt4(Object obj, float f, float f2, float f3, byte b) {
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
                vt4 vt4Var = ((fu4) obj).b;
                vt4Var.d = f3 * floatValue;
                vt4Var.e = f2 * floatValue;
                vt4Var.i = floatValue * f;
                return;
            case 1:
                kc5 kc5Var = (kc5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kc5Var.z0 = me4.A(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                kc5Var.s0 = f2 * floatValue2;
                kc5Var.t0 = f * floatValue2;
                kc5Var.invalidate();
                return;
            default:
                enc encVar = (enc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                encVar.f1 = me4.A(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                encVar.Y0 = f2 * floatValue3;
                encVar.Z0 = f * floatValue3;
                encVar.s.invalidate();
                return;
        }
    }
}
