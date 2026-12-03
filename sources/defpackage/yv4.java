package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yv4 extends AnimatorListenerAdapter {
    public final byte a;
    public final bw4 b;

    public yv4(bw4 bw4Var, byte b) {
        this.a = b;
        this.b = bw4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bw4 bw4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                bw4Var.b.d = 0.0f;
                bw4Var.e0 = null;
                bw4Var.j(bw4Var.M);
                return;
            case 1:
                super.onAnimationEnd(animator);
                bw4Var.b.d = 0.0f;
                bw4Var.e0 = null;
                bw4Var.j(bw4Var.M);
                return;
            case 2:
                super.onAnimationEnd(animator);
                bw4Var.b.d = 0.0f;
                bw4Var.e0 = null;
                bw4Var.j(bw4Var.M);
                return;
            default:
                super.onAnimationEnd(animator);
                bw4Var.b.d = 0.0f;
                bw4Var.e0 = null;
                bw4Var.j(bw4Var.M);
                return;
        }
    }
}
