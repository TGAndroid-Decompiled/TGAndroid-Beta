package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ww1 extends AnimatorListenerAdapter {
    public final rt7 a;

    public ww1(rt7 rt7Var) {
        this.a = rt7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.u(1.0f);
    }
}
