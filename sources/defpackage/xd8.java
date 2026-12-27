package defpackage;

import android.animation.ValueAnimator;
public final class xd8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ce8 b;

    public xd8(ce8 ce8Var, byte b) {
        this.a = b;
        this.b = ce8Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final ce8 ce8Var = this.b;
        switch (b) {
            case 0:
                ce8Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        ce8 ce8Var2 = ce8Var;
                        switch (b2) {
                            case 0:
                                ce8Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                c89 c89Var = ce8Var2.a;
                                if (c89Var != null) {
                                    c89Var.n2();
                                    return;
                                }
                                return;
                            default:
                                ce8Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                c89 c89Var2 = ce8Var2.a;
                                if (c89Var2 != null) {
                                    c89Var2.n2();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                ce8Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        ce8 ce8Var2 = ce8Var;
                        switch (b2) {
                            case 0:
                                ce8Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                c89 c89Var = ce8Var2.a;
                                if (c89Var != null) {
                                    c89Var.n2();
                                    return;
                                }
                                return;
                            default:
                                ce8Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                c89 c89Var2 = ce8Var2.a;
                                if (c89Var2 != null) {
                                    c89Var2.n2();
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
