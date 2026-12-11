package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vx0 extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final ax0 c;
    public final fy0 d;

    public vx0(fy0 fy0Var, int i, int i2, ax0 ax0Var) {
        this.d = fy0Var;
        this.a = i;
        this.b = i2;
        this.c = ax0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = vo2.f(1.0f, this.a, this.b);
        fy0 fy0Var = this.d;
        fy0Var.S = f;
        fy0Var.i();
        ey0 ey0Var = fy0Var.f;
        ey0Var.invalidate();
        cy0 cy0Var = fy0Var.Y;
        cy0Var.setBackgroundColor(fy0Var.S);
        ax0 ax0Var = this.c;
        ax0Var.b(cy0Var, 1.0f);
        fy0Var.a = ax0Var.a(jwb.xj);
        ey0Var.invalidate();
    }
}
