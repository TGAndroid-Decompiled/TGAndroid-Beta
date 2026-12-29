package defpackage;

import android.animation.Animator;
public final class wj2 implements Animator.AnimatorListener {
    public final xj2 a;
    public final zj2 b;

    public wj2(zj2 zj2Var, xj2 xj2Var) {
        this.b = zj2Var;
        this.a = xj2Var;
    }

    @Override
    public final void onAnimationRepeat(Animator animator) {
        zj2 zj2Var = this.b;
        xj2 xj2Var = this.a;
        zj2Var.a(1.0f, xj2Var, true);
        xj2Var.k = xj2Var.e;
        xj2Var.l = xj2Var.f;
        xj2Var.m = xj2Var.g;
        xj2Var.a((xj2Var.j + 1) % xj2Var.i.length);
        if (zj2Var.f) {
            zj2Var.f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            if (xj2Var.n) {
                xj2Var.n = false;
                return;
            }
            return;
        }
        zj2Var.e += 1.0f;
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        this.b.e = 0.0f;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
    }
}
