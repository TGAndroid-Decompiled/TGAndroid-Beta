package defpackage;

import android.animation.Animator;
public final class zj2 implements Animator.AnimatorListener {
    public final ak2 a;
    public final ck2 b;

    public zj2(ck2 ck2Var, ak2 ak2Var) {
        this.b = ck2Var;
        this.a = ak2Var;
    }

    @Override
    public final void onAnimationRepeat(Animator animator) {
        ck2 ck2Var = this.b;
        ak2 ak2Var = this.a;
        ck2Var.a(1.0f, ak2Var, true);
        ak2Var.k = ak2Var.e;
        ak2Var.l = ak2Var.f;
        ak2Var.m = ak2Var.g;
        ak2Var.a((ak2Var.j + 1) % ak2Var.i.length);
        if (ck2Var.f) {
            ck2Var.f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            if (ak2Var.n) {
                ak2Var.n = false;
                return;
            }
            return;
        }
        ck2Var.e += 1.0f;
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
