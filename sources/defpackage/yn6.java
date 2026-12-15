package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class yn6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final co6 b;

    public yn6(co6 co6Var, byte b) {
        this.a = b;
        this.b = co6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        co6 co6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                co6Var.d.setAlpha(floatValue);
                co6Var.e.setAlpha(floatValue);
                co6Var.f.setProgress(floatValue);
                FrameLayout frameLayout = co6Var.x;
                frameLayout.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                return;
            default:
                co6Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                co6Var.f.setProgress(floatValue2);
                co6Var.d.setAlpha(floatValue2);
                co6Var.e.setAlpha(floatValue2);
                FrameLayout frameLayout2 = co6Var.x;
                frameLayout2.setAlpha(floatValue2);
                float f2 = (floatValue2 * 0.5f) + 0.5f;
                frameLayout2.setScaleX(f2);
                frameLayout2.setScaleY(f2);
                return;
        }
    }
}
