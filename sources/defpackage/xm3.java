package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xm3 extends AnimatorListenerAdapter {
    public final byte a;
    public final ym3 b;

    public xm3(ym3 ym3Var, byte b) {
        this.a = b;
        this.b = ym3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ym3 ym3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = ym3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == ym3Var.e) {
                    ym3Var.e = null;
                    return;
                }
                return;
            default:
                Runnable runnable2 = ym3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == ym3Var.e) {
                    ym3Var.e = null;
                    return;
                }
                return;
        }
    }
}
