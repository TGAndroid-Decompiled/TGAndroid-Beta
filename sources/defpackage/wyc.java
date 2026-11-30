package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wyc extends AnimatorListenerAdapter {
    public final s12 a;
    public final ewc b;
    public final xyc c;

    public wyc(xyc xycVar, s12 s12Var, ewc ewcVar) {
        this.c = xycVar;
        this.a = s12Var;
        this.b = ewcVar;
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
            hl.u1(this.b);
        }
    }
}
