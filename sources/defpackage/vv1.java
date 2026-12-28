package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vv1 extends AnimatorListenerAdapter {
    public final byte a;
    public final wn7 b;

    public vv1(wn7 wn7Var, byte b) {
        this.a = b;
        this.b = wn7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wn7 wn7Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                wn7Var.u(1.0f);
                return;
            default:
                super.onAnimationEnd(animator);
                wn7Var.u(1.0f);
                return;
        }
    }
}
