package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zrf extends AnimatorListenerAdapter {
    public final v22 a;
    public final hpf b;
    public final asf c;

    public zrf(asf asfVar, v22 v22Var, hpf hpfVar) {
        this.c = asfVar;
        this.a = v22Var;
        this.b = hpfVar;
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
            nm.x1(this.b);
        }
    }
}
