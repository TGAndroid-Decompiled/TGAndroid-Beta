package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class wn6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ao6 b;

    public wn6(ao6 ao6Var, byte b) {
        this.a = b;
        this.b = ao6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ao6 ao6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ao6Var.d.setAlpha(floatValue);
                ao6Var.e.setAlpha(floatValue);
                ao6Var.f.setProgress(floatValue);
                FrameLayout frameLayout = ao6Var.x;
                frameLayout.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                return;
            default:
                ao6Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ao6Var.f.setProgress(floatValue2);
                ao6Var.d.setAlpha(floatValue2);
                ao6Var.e.setAlpha(floatValue2);
                FrameLayout frameLayout2 = ao6Var.x;
                frameLayout2.setAlpha(floatValue2);
                float f2 = (floatValue2 * 0.5f) + 0.5f;
                frameLayout2.setScaleX(f2);
                frameLayout2.setScaleY(f2);
                return;
        }
    }
}
