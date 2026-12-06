package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yt4 extends AnimatorListenerAdapter {
    public final byte a;
    public final zt4 b;

    public yt4(zt4 zt4Var, byte b) {
        this.a = b;
        this.b = zt4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zt4 zt4Var = this.b;
        switch (b) {
            case 0:
                yt7.f(zt4Var.r.a).j(zt4Var.f);
                zt4Var.requestLayout();
                return;
            default:
                zt4Var.d = null;
                zt4Var.a = null;
                zt4Var.b = false;
                return;
        }
    }
}
