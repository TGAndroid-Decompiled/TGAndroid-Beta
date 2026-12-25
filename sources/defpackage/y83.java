package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class y83 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final b93 e;

    public y83(b93 b93Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.e = b93Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        b93 b93Var = this.e;
        b93Var.J = false;
        if (!this.a) {
            b93Var.d(this.b, this.c, this.d, true);
        }
    }
}
