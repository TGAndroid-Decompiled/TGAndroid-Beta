package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xv1 extends AnimatorListenerAdapter {
    public final nl7 a;

    public xv1(nl7 nl7Var) {
        this.a = nl7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.t(1.0f);
    }
}
