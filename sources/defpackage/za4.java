package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class za4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final db4 b;

    public za4(db4 db4Var, byte b) {
        this.a = b;
        this.b = db4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        db4 db4Var = this.b;
        switch (b) {
            case 0:
                db4Var.g(an.d2(db4Var.Q, db4Var.n0, db4Var.V.getAnimatedFraction()));
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                db4Var.s0 = floatValue;
                db4Var.setAlpha(floatValue);
                cb4 cb4Var = db4Var.M;
                if (cb4Var != null) {
                    cb4Var.setScaleX(Utilities.i(db4Var.s0 * 1.25f, 1.0f, 0.0f) * an.V1(0.9f, 1.0f, db4Var.o0));
                    db4Var.M.setScaleY(Utilities.i(db4Var.s0 * 1.25f, 1.0f, 0.0f) * an.V1(0.9f, 1.0f, db4Var.o0));
                    db4Var.M.setAlpha(Math.max(0.0f, db4Var.s0 - 0.8f) * db4Var.o0 * 5.0f);
                }
                db4Var.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                db4Var.o0 = floatValue2;
                cb4 cb4Var2 = db4Var.M;
                if (cb4Var2 != null) {
                    cb4Var2.setScaleX(Utilities.i(db4Var.s0 * 1.25f, 1.0f, 0.0f) * an.V1(0.9f, 1.0f, floatValue2));
                    db4Var.M.setScaleY(Utilities.i(db4Var.s0 * 1.25f, 1.0f, 0.0f) * an.V1(0.9f, 1.0f, db4Var.o0));
                    db4Var.M.setAlpha(Math.max(0.0f, db4Var.s0 - 0.8f) * db4Var.o0 * 5.0f);
                    return;
                }
                return;
            case 3:
                db4Var.k();
                return;
            case 4:
                db4Var.k();
                return;
            default:
                float d2 = an.d2(db4Var.n0, db4Var.Q, valueAnimator.getAnimatedFraction());
                db4Var.T = d2;
                db4Var.g(d2);
                return;
        }
    }
}
