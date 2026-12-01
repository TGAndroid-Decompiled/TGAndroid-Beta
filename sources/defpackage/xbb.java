package defpackage;

import android.animation.ValueAnimator;
public final class xbb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ecb b;
    public final float c;
    public final float d;

    public xbb(ecb ecbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = ecbVar;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        ecb ecbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ecbVar.setScrollY((int) gl.S1(f2, 0.0f, floatValue));
                dcb dcbVar = ecbVar.b0;
                dcbVar.x = gl.S1(f, 0.0f, floatValue);
                dcbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ecbVar.setScrollY((int) gl.S1(f2, Math.min((ecbVar.getMeasuredHeight() - ecbVar.u0) - gl.M(64.0f), ecbVar.r0.getBottom() - ecbVar.getMeasuredHeight()), floatValue2));
                dcb dcbVar2 = ecbVar.b0;
                dcbVar2.x = gl.S1(f, 1.0f, floatValue2);
                dcbVar2.invalidate();
                return;
        }
    }
}
