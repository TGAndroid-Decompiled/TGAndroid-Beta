package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x99 extends AnimatorListenerAdapter {
    public final w99 a;
    public final y99 b;

    public x99(y99 y99Var, w99 w99Var) {
        this.b = y99Var;
        this.a = w99Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        w99 w99Var = this.a;
        w99Var.setLayerType(0, null);
        this.b.d.removeView(w99Var);
    }
}
