package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class xl7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yl7 b;

    public xl7(yl7 yl7Var, byte b) {
        this.a = b;
        this.b = yl7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yl7 yl7Var = this.b;
        switch (b) {
            case 0:
                yl7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yl7Var.n = floatValue;
                View view = yl7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - yl7Var.n);
                view.setScaleY(1.0f - yl7Var.n);
                yl7Var.c.setColorFilter(new PorterDuffColorFilter(co2.f(yl7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                yl7Var.a.invalidate();
                return;
        }
    }
}
