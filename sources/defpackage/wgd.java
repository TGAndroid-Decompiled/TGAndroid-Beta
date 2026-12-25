package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wgd extends AnimatorListenerAdapter {
    public final y42 a;
    public final ded b;
    public final xgd c;

    public wgd(xgd xgdVar, y42 y42Var, ded dedVar) {
        this.c = xgdVar;
        this.a = y42Var;
        this.b = dedVar;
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
            cn.x1(this.b);
        }
    }
}
