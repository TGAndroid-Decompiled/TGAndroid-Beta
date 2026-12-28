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
                yl8Var.a.n.setVisibility(8);
                return;
            default:
                yl8Var.a.h.setVisibility(8);
                return;
        }
    }
}
