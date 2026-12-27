package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wq3 extends AnimatorListenerAdapter {
    public final byte a;
    public final xq3 b;

    public wq3(xq3 xq3Var, byte b) {
        this.a = b;
        this.b = xq3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xq3 xq3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = xq3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == xq3Var.e) {
                    xq3Var.e = null;
                    return;
                }
                return;
            default:
                Runnable runnable2 = xq3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == xq3Var.e) {
                    xq3Var.e = null;
                    return;
                }
                return;
        }
    }
}
