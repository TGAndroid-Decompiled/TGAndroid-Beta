package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xm8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ym8 b;

    public xm8(ym8 ym8Var, byte b) {
        this.a = b;
        this.b = ym8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ym8 ym8Var = this.b;
        switch (b) {
            case 0:
                ym8Var.h = false;
                ym8Var.a = ym8Var.c;
                ym8Var.invalidate();
                int i = ym8Var.K;
                if (i >= 0) {
                    ym8Var.b(i);
                    ym8Var.K = -1;
                    return;
                }
                return;
            default:
                ym8Var.n = false;
                ym8Var.h = false;
                ym8Var.invalidate();
                int i2 = ym8Var.K;
                if (i2 >= 0) {
                    ym8Var.b(i2);
                    ym8Var.K = -1;
                }
                ym8Var.a();
                return;
        }
    }
}
