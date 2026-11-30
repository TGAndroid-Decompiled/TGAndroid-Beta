package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zu1 extends AnimatorListenerAdapter {
    public final pi7 a;

    public zu1(pi7 pi7Var) {
        this.a = pi7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.q(1.0f);
    }
}
