package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xm8 extends AnimatorListenerAdapter {
    public final byte a;
    public final an8 b;

    public xm8(an8 an8Var, byte b) {
        this.a = b;
        this.b = an8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        an8 an8Var = this.b;
        switch (b) {
            case 0:
                an8Var.v1 = null;
                return;
            default:
                an8Var.w1 = null;
                return;
        }
    }
}
