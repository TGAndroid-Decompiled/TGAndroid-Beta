package defpackage;

import android.animation.ValueAnimator;
import android.widget.TextView;
public final class z28 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final l38 b;

    public z28(l38 l38Var, byte b) {
        this.a = b;
        this.b = l38Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l38 l38Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l38Var.b0 = floatValue;
                l38Var.h(floatValue);
                l38Var.setAlpha(l38Var.b0);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = l38Var.e;
                b6Var.setScaleX(gl.S1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(gl.S1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(gl.S1(0.0f, 1.0f, floatValue2));
                TextView textView = l38Var.x;
                textView.setScaleX(gl.S1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(gl.S1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(gl.S1(1.0f, 0.0f, floatValue2));
                l38Var.s.setAlpha(gl.S1(0.0f, 1.0f, floatValue2));
                return;
        }
    }
}
