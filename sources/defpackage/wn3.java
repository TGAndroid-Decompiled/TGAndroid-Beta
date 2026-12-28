package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wn3 extends AnimatorListenerAdapter {
    public final byte a;
    public final xn3 b;

    public wn3(xn3 xn3Var, byte b) {
        this.a = b;
        this.b = xn3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xn3 xn3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = xn3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == xn3Var.e) {
                    xn3Var.e = null;
                    return;
                }
                return;
            default:
                Runnable runnable2 = xn3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == xn3Var.e) {
                    xn3Var.e = null;
                    return;
                }
                return;
        }
    }
}
