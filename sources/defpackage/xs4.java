package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xs4 extends AnimatorListenerAdapter {
    public final byte a;
    public final ys4 b;

    public xs4(ys4 ys4Var, byte b) {
        this.a = b;
        this.b = ys4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ys4 ys4Var = this.b;
        switch (b) {
            case 0:
                ws7.f(ys4Var.r.a).j(ys4Var.f);
                ys4Var.requestLayout();
                return;
            default:
                ys4Var.d = null;
                ys4Var.a = null;
                ys4Var.b = false;
                return;
        }
    }
}
