package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yb9 extends AnimatorListenerAdapter {
    public final xb9 a;
    public final zb9 b;

    public yb9(zb9 zb9Var, xb9 xb9Var) {
        this.b = zb9Var;
        this.a = xb9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        xb9 xb9Var = this.a;
        xb9Var.setLayerType(0, null);
        this.b.d.removeView(xb9Var);
    }
}
