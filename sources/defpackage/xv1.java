package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xv1 extends AnimatorListenerAdapter {
    public final yl7 a;

    public xv1(yl7 yl7Var) {
        this.a = yl7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.t(1.0f);
    }
}
