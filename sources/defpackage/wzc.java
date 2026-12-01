package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wzc extends AnimatorListenerAdapter {
    public final j22 a;
    public final fxc b;
    public final xzc c;

    public wzc(xzc xzcVar, j22 j22Var, fxc fxcVar) {
        this.c = xzcVar;
        this.a = j22Var;
        this.b = fxcVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        this.c.b();
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.b();
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        if (this.a != null) {
            gl.u1(this.b);
        }
    }
}
