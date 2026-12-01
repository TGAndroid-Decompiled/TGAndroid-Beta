package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xh8 extends AnimatorListenerAdapter {
    public final byte a;
    public final yh8 b;

    public xh8(yh8 yh8Var, byte b) {
        this.a = b;
        this.b = yh8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yh8 yh8Var = this.b;
        switch (b) {
            case 0:
                yh8Var.a.n.setVisibility(8);
                return;
            default:
                yh8Var.a.h.setVisibility(8);
                return;
        }
    }
}
