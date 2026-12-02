package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x53 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final a63 e;

    public x53(a63 a63Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.e = a63Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a63 a63Var = this.e;
        a63Var.G = false;
        if (!this.a) {
            a63Var.d(this.b, this.c, this.d, true);
        }
    }
}
