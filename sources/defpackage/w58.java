package defpackage;

import android.animation.ValueAnimator;
public final class w58 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final b68 b;

    public w58(b68 b68Var, byte b) {
        this.a = b;
        this.b = b68Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final b68 b68Var = this.b;
        switch (b) {
            case 0:
                b68Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        b68 b68Var2 = b68Var;
                        switch (b2) {
                            case 0:
                                b68Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                iv8 iv8Var = b68Var2.a;
                                if (iv8Var != null) {
                                    iv8Var.o2();
                                    return;
                                }
                                return;
                            default:
                                b68Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                iv8 iv8Var2 = b68Var2.a;
                                if (iv8Var2 != null) {
                                    iv8Var2.o2();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                b68Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        b68 b68Var2 = b68Var;
                        switch (b2) {
                            case 0:
                                b68Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                iv8 iv8Var = b68Var2.a;
                                if (iv8Var != null) {
                                    iv8Var.o2();
                                    return;
                                }
                                return;
                            default:
                                b68Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                iv8 iv8Var2 = b68Var2.a;
                                if (iv8Var2 != null) {
                                    iv8Var2.o2();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
        }
    }
}
