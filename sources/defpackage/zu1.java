package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zu1 extends AnimatorListenerAdapter {
    public final sj7 a;

    public zu1(sj7 sj7Var) {
        this.a = sj7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.q(1.0f);
    }
}
