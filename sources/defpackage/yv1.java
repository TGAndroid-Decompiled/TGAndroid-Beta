package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yv1 extends AnimatorListenerAdapter {
    public final ml7 a;

    public yv1(ml7 ml7Var) {
        this.a = ml7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.t(1.0f);
    }
}
