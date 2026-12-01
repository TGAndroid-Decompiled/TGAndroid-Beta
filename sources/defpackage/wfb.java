package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wfb extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final vgb c;

    public wfb(vgb vgbVar, int i, int i2) {
        this.c = vgbVar;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.M(this.a, this.b);
    }
}
