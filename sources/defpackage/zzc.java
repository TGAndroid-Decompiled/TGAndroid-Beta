package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zzc extends AnimatorListenerAdapter {
    public final j22 a;
    public final ixc b;
    public final a0d c;

    public zzc(a0d a0dVar, j22 j22Var, ixc ixcVar) {
        this.c = a0dVar;
        this.a = j22Var;
        this.b = ixcVar;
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
