package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vv1 extends AnimatorListenerAdapter {
    public final cp7 a;

    public vv1(cp7 cp7Var) {
        this.a = cp7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.u(1.0f);
    }
}
