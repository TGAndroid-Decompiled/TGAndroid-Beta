package defpackage;

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;
public final class yl5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final View f;

    public yl5(View view, int i, int i2, int i3, int i4, byte b) {
        this.a = b;
        this.f = view;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.e;
        int i2 = this.d;
        int i3 = this.c;
        int i4 = this.b;
        View view = this.f;
        switch (b) {
            case 0:
                zl5 zl5Var = (zl5) view;
                zl5Var.P = mr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                zl5Var.Q = mr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                zl5Var.J.setColorFilter(new PorterDuffColorFilter(zl5Var.P, PorterDuff.Mode.MULTIPLY));
                zl5Var.I.setColor(zl5Var.P);
                zl5Var.r.setColor(zl5Var.Q);
                zl5Var.N.d(mr2.p(zl5Var.Q, 38));
                zl5Var.invalidate();
                return;
            case 1:
                um5 um5Var = (um5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                um5Var.E0 = mr2.f(floatValue, i4, i3);
                int f = mr2.f(floatValue, i2, i);
                um5Var.G0 = f;
                um5Var.W.setColor(f);
                if (um5Var.V > 0.0f) {
                    um5Var.invalidate();
                    return;
                }
                return;
            default:
                sib sibVar = (sib) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sibVar.r = mr2.f(floatValue2, i4, i3);
                sibVar.s = mr2.f(floatValue2, i2, i);
                sibVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{sibVar.r, sibVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                sibVar.invalidate();
                return;
        }
    }
}
