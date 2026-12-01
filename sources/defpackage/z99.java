package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class z99 extends AnimatorListenerAdapter {
    public final y99 a;
    public final aa9 b;

    public z99(aa9 aa9Var, y99 y99Var) {
        this.b = aa9Var;
        this.a = y99Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        y99 y99Var = this.a;
        y99Var.setLayerType(0, null);
        this.b.d.removeView(y99Var);
    }
}
