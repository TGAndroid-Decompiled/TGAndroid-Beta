package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class w53 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final z53 e;

    public w53(z53 z53Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.e = z53Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        z53 z53Var = this.e;
        z53Var.J = false;
        if (!this.a) {
            z53Var.d(this.b, this.c, this.d, true);
        }
    }
}
