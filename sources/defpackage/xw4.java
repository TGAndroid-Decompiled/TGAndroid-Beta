package defpackage;

import android.animation.ValueAnimator;
public final class xw4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final Object e;

    public xw4(Object obj, float f, float f2, float f3, byte b) {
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
                uw4 uw4Var = ((ex4) obj).b;
                uw4Var.d = f3 * floatValue;
                uw4Var.e = f2 * floatValue;
                uw4Var.i = floatValue * f;
                return;
            case 1:
                uh5 uh5Var = (uh5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uh5Var.z0 = go4.z(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                uh5Var.s0 = f2 * floatValue2;
                uh5Var.t0 = f * floatValue2;
                uh5Var.invalidate();
                return;
            default:
                ouc oucVar = (ouc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oucVar.f1 = go4.z(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                oucVar.Y0 = f2 * floatValue3;
                oucVar.Z0 = f * floatValue3;
                oucVar.s.invalidate();
                return;
        }
    }
}
