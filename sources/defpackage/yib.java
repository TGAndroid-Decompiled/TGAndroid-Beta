package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yib extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final xjb c;

    public yib(xjb xjbVar, int i, int i2) {
        this.c = xjbVar;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.M(this.a, this.b);
    }
}
