package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class xm6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bn6 b;

    public xm6(bn6 bn6Var, byte b) {
        this.a = b;
        this.b = bn6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bn6 bn6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bn6Var.d.setAlpha(floatValue);
                bn6Var.e.setAlpha(floatValue);
                bn6Var.f.setProgress(floatValue);
                FrameLayout frameLayout = bn6Var.x;
                frameLayout.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                return;
            default:
                bn6Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bn6Var.f.setProgress(floatValue2);
                bn6Var.d.setAlpha(floatValue2);
                bn6Var.e.setAlpha(floatValue2);
                FrameLayout frameLayout2 = bn6Var.x;
                frameLayout2.setAlpha(floatValue2);
                float f2 = (floatValue2 * 0.5f) + 0.5f;
                frameLayout2.setScaleX(f2);
                frameLayout2.setScaleY(f2);
                return;
        }
    }
}
