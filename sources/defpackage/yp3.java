package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yp3 extends AnimatorListenerAdapter {
    public final byte a;
    public final zp3 b;

    public yp3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = zp3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == zp3Var.e) {
                    zp3Var.e = null;
                    return;
                }
                return;
            default:
                Runnable runnable2 = zp3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == zp3Var.e) {
                    zp3Var.e = null;
                    return;
                }
                return;
        }
    }
}
