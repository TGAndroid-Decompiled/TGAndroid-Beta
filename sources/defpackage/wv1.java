package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wv1 extends AnimatorListenerAdapter {
    public final lj7 a;

    public wv1(lj7 lj7Var) {
        this.a = lj7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.q(1.0f);
    }
}
