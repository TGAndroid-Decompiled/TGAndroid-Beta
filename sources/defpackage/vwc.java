package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vwc extends AnimatorListenerAdapter {
    public final j22 a;
    public final ixc b;
    public final wwc c;

    public vwc(wwc wwcVar, j22 j22Var, ixc ixcVar) {
        this.c = wwcVar;
        this.a = j22Var;
        this.b = ixcVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        this.c.a(false);
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.a(true);
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        if (this.a != null) {
            gl.u1(this.b);
        }
    }
}
