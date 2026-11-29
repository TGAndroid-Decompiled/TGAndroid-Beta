package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class w79 extends AnimatorListenerAdapter {
    public final v79 a;
    public final x79 b;

    public w79(x79 x79Var, v79 v79Var) {
        this.b = x79Var;
        this.a = v79Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        v79 v79Var = this.a;
        v79Var.setLayerType(0, null);
        this.b.d.removeView(v79Var);
    }
}
