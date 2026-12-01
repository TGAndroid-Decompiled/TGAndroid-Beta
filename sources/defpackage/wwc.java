package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wwc extends AnimatorListenerAdapter {
    public final j22 a;
    public final jxc b;
    public final xwc c;

    public wwc(xwc xwcVar, j22 j22Var, jxc jxcVar) {
        this.c = xwcVar;
        this.a = j22Var;
        this.b = jxcVar;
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
