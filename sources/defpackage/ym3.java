package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ym3 extends AnimatorListenerAdapter {
    public final byte a;
    public final zm3 b;

    public ym3(zm3 zm3Var, byte b) {
        this.a = b;
        this.b = zm3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = zm3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == zm3Var.e) {
                    zm3Var.e = null;
                    return;
                }
                return;
            default:
                Runnable runnable2 = zm3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == zm3Var.e) {
                    zm3Var.e = null;
                    return;
                }
                return;
        }
    }
}
