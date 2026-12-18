package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class y94 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ca4 b;

    public y94(ca4 ca4Var, byte b) {
        this.a = b;
        this.b = ca4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ca4 ca4Var = this.b;
        switch (b) {
            case 0:
                ca4Var.g(cm.c2(ca4Var.Q, ca4Var.n0, ca4Var.V.getAnimatedFraction()));
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ca4Var.s0 = floatValue;
                ca4Var.setAlpha(floatValue);
                ba4 ba4Var = ca4Var.M;
                if (ba4Var != null) {
                    ba4Var.setScaleX(Utilities.i(ca4Var.s0 * 1.25f, 1.0f, 0.0f) * cm.U1(0.9f, 1.0f, ca4Var.o0));
                    ca4Var.M.setScaleY(Utilities.i(ca4Var.s0 * 1.25f, 1.0f, 0.0f) * cm.U1(0.9f, 1.0f, ca4Var.o0));
                    ca4Var.M.setAlpha(Math.max(0.0f, ca4Var.s0 - 0.8f) * ca4Var.o0 * 5.0f);
                }
                ca4Var.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ca4Var.o0 = floatValue2;
                ba4 ba4Var2 = ca4Var.M;
                if (ba4Var2 != null) {
                    ba4Var2.setScaleX(Utilities.i(ca4Var.s0 * 1.25f, 1.0f, 0.0f) * cm.U1(0.9f, 1.0f, floatValue2));
                    ca4Var.M.setScaleY(Utilities.i(ca4Var.s0 * 1.25f, 1.0f, 0.0f) * cm.U1(0.9f, 1.0f, ca4Var.o0));
                    ca4Var.M.setAlpha(Math.max(0.0f, ca4Var.s0 - 0.8f) * ca4Var.o0 * 5.0f);
                    return;
                }
                return;
            case 3:
                ca4Var.k();
                return;
            case 4:
                ca4Var.k();
                return;
            default:
                float c2 = cm.c2(ca4Var.n0, ca4Var.Q, valueAnimator.getAnimatedFraction());
                ca4Var.T = c2;
                ca4Var.g(c2);
                return;
        }
    }
}
