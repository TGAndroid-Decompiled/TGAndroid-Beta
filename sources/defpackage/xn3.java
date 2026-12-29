package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xn3 extends AnimatorListenerAdapter {
    public final byte a;
    public final yn3 b;

    public xn3(yn3 yn3Var, byte b) {
        this.a = b;
        this.b = yn3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yn3 yn3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = yn3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == yn3Var.e) {
                    yn3Var.e = null;
                    return;
                }
                return;
            default:
                Runnable runnable2 = yn3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == yn3Var.e) {
                    yn3Var.e = null;
                    return;
                }
                return;
        }
    }
}
