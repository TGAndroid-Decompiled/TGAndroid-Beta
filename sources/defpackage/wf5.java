package defpackage;

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;
public final class wf5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final View f;

    public wf5(View view, int i, int i2, int i3, int i4, byte b) {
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
                xf5 xf5Var = (xf5) view;
                xf5Var.M = hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                xf5Var.N = hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                xf5Var.G.setColorFilter(new PorterDuffColorFilter(xf5Var.M, PorterDuff.Mode.MULTIPLY));
                xf5Var.F.setColor(xf5Var.M);
                xf5Var.r.setColor(xf5Var.N);
                xf5Var.K.d(hp2.o(xf5Var.N, 38));
                xf5Var.invalidate();
                return;
            case 1:
                tg5 tg5Var = (tg5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg5Var.B0 = hp2.f(floatValue, i4, i3);
                int f = hp2.f(floatValue, i2, i);
                tg5Var.D0 = f;
                tg5Var.T.setColor(f);
                if (tg5Var.S > 0.0f) {
                    tg5Var.invalidate();
                    return;
                }
                return;
            default:
                u9b u9bVar = (u9b) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u9bVar.r = hp2.f(floatValue2, i4, i3);
                u9bVar.s = hp2.f(floatValue2, i2, i);
                u9bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{u9bVar.r, u9bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                u9bVar.invalidate();
                return;
        }
    }
}
