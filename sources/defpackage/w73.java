package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class w73 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final z73 e;

    public w73(z73 z73Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.e = z73Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        z73 z73Var = this.e;
        z73Var.J = false;
        if (!this.a) {
            z73Var.d(this.b, this.c, this.d, true);
        }
    }
}
