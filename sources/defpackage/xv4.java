package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xv4 extends AnimatorListenerAdapter {
    public final byte a;
    public final aw4 b;

    public xv4(aw4 aw4Var, byte b) {
        this.a = b;
        this.b = aw4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        aw4 aw4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                aw4Var.b.d = 0.0f;
                aw4Var.e0 = null;
                aw4Var.j(aw4Var.M);
                return;
            case 1:
                super.onAnimationEnd(animator);
                aw4Var.b.d = 0.0f;
                aw4Var.e0 = null;
                aw4Var.j(aw4Var.M);
                return;
            case 2:
                super.onAnimationEnd(animator);
                aw4Var.b.d = 0.0f;
                aw4Var.e0 = null;
                aw4Var.j(aw4Var.M);
                return;
            default:
                super.onAnimationEnd(animator);
                aw4Var.b.d = 0.0f;
                aw4Var.e0 = null;
                aw4Var.j(aw4Var.M);
                return;
        }
    }
}
