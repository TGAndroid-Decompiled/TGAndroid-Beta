package defpackage;

import android.animation.ValueAnimator;
public final class z58 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final e68 b;

    public z58(e68 e68Var, byte b) {
        this.a = b;
        this.b = e68Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final e68 e68Var = this.b;
        switch (b) {
            case 0:
                e68Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        e68 e68Var2 = e68Var;
                        switch (b2) {
                            case 0:
                                e68Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                lv8 lv8Var = e68Var2.a;
                                if (lv8Var != null) {
                                    lv8Var.o2();
                                    return;
                                }
                                return;
                            default:
                                e68Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                lv8 lv8Var2 = e68Var2.a;
                                if (lv8Var2 != null) {
                                    lv8Var2.o2();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                e68Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        e68 e68Var2 = e68Var;
                        switch (b2) {
                            case 0:
                                e68Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                lv8 lv8Var = e68Var2.a;
                                if (lv8Var != null) {
                                    lv8Var.o2();
                                    return;
                                }
                                return;
                            default:
                                e68Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                lv8 lv8Var2 = e68Var2.a;
                                if (lv8Var2 != null) {
                                    lv8Var2.o2();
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
