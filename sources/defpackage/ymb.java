package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ymb extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final xnb c;

    public ymb(xnb xnbVar, int i, int i2) {
        this.c = xnbVar;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.M(this.a, this.b);
    }
}
