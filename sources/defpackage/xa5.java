package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xa5 extends AnimatorListenerAdapter {
    public final jc5 a;

    public xa5(jc5 jc5Var) {
        this.a = jc5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.M2 = null;
    }
}
