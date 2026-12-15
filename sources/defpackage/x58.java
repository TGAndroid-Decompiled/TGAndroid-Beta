package defpackage;

import android.animation.ValueAnimator;
public final class x58 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final c68 b;

    public x58(c68 c68Var, byte b) {
        this.a = b;
        this.b = c68Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final c68 c68Var = this.b;
        switch (b) {
            case 0:
                c68Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        c68 c68Var2 = c68Var;
                        switch (b2) {
                            case 0:
                                c68Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                jv8 jv8Var = c68Var2.a;
                                if (jv8Var != null) {
                                    jv8Var.o2();
                                    return;
                                }
                                return;
                            default:
                                c68Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                jv8 jv8Var2 = c68Var2.a;
                                if (jv8Var2 != null) {
                                    jv8Var2.o2();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                c68Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        c68 c68Var2 = c68Var;
                        switch (b2) {
                            case 0:
                                c68Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                jv8 jv8Var = c68Var2.a;
                                if (jv8Var != null) {
                                    jv8Var.o2();
                                    return;
                                }
                                return;
                            default:
                                c68Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                jv8 jv8Var2 = c68Var2.a;
                                if (jv8Var2 != null) {
                                    jv8Var2.o2();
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
