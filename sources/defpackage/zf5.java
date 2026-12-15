package defpackage;

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;
public final class zf5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final View f;

    public zf5(View view, int i, int i2, int i3, int i4, byte b) {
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
                ag5 ag5Var = (ag5) view;
                ag5Var.M = hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                ag5Var.N = hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                ag5Var.G.setColorFilter(new PorterDuffColorFilter(ag5Var.M, PorterDuff.Mode.MULTIPLY));
                ag5Var.F.setColor(ag5Var.M);
                ag5Var.r.setColor(ag5Var.N);
                ag5Var.K.d(hp2.o(ag5Var.N, 38));
                ag5Var.invalidate();
                return;
            case 1:
                wg5 wg5Var = (wg5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wg5Var.B0 = hp2.f(floatValue, i4, i3);
                int f = hp2.f(floatValue, i2, i);
                wg5Var.D0 = f;
                wg5Var.T.setColor(f);
                if (wg5Var.S > 0.0f) {
                    wg5Var.invalidate();
                    return;
                }
                return;
            default:
                y9b y9bVar = (y9b) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y9bVar.r = hp2.f(floatValue2, i4, i3);
                y9bVar.s = hp2.f(floatValue2, i2, i);
                y9bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{y9bVar.r, y9bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                y9bVar.invalidate();
                return;
        }
    }
}
