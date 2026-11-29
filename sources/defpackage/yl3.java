package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yl3 extends AnimatorListenerAdapter {
    public final byte a;
    public final zl3 b;

    public yl3(zl3 zl3Var, byte b) {
        this.a = b;
        this.b = zl3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zl3 zl3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = zl3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == zl3Var.e) {
                    zl3Var.e = null;
                    return;
                }
                return;
            default:
                Runnable runnable2 = zl3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == zl3Var.e) {
                    zl3Var.e = null;
                    return;
                }
                return;
        }
    }
}
