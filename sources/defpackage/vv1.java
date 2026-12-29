package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vv1 extends AnimatorListenerAdapter {
    public final byte a;
    public final bp7 b;

    public vv1(bp7 bp7Var, byte b) {
        this.a = b;
        this.b = bp7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bp7 bp7Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                bp7Var.u(1.0f);
                return;
            default:
                super.onAnimationEnd(animator);
                bp7Var.u(1.0f);
                return;
        }
    }
}
