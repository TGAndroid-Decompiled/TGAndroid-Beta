package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class y53 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final b63 e;

    public y53(b63 b63Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.e = b63Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        b63 b63Var = this.e;
        b63Var.G = false;
        if (!this.a) {
            b63Var.d(this.b, this.c, this.d, true);
        }
    }
}
