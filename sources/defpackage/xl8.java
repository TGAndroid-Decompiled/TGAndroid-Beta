package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xl8 extends AnimatorListenerAdapter {
    public final byte a;
    public final yl8 b;

    public xl8(yl8 yl8Var, byte b) {
        this.a = b;
        this.b = yl8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yl8 yl8Var = this.b;
        switch (b) {
            case 0:
                yl8Var.h = false;
                yl8Var.a = yl8Var.c;
                yl8Var.invalidate();
                int i = yl8Var.K;
                if (i >= 0) {
                    yl8Var.b(i);
                    yl8Var.K = -1;
                    return;
                }
                return;
            default:
                yl8Var.n = false;
                yl8Var.h = false;
                yl8Var.invalidate();
                int i2 = yl8Var.K;
                if (i2 >= 0) {
                    yl8Var.b(i2);
                    yl8Var.K = -1;
                }
                yl8Var.a();
                return;
        }
    }
}
