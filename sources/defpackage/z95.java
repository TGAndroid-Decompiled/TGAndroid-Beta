package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class z95 extends AnimatorListenerAdapter {
    public final lb5 a;

    public z95(lb5 lb5Var) {
        this.a = lb5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.Q2 = null;
    }
}
