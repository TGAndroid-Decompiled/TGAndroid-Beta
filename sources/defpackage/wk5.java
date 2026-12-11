package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wk5 extends AnimatorListenerAdapter {
    public final float[] a;
    public final float b;
    public final float c;
    public final boolean d;
    public final xk5 e;

    public wk5(xk5 xk5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = xk5Var;
        this.a = fArr;
        this.b = f;
        this.c = f2;
        this.d = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        float[] fArr = this.a;
        fArr[0] = 1.0f;
        this.e.a.b.l = am.U1(this.b, this.c, 1.0f);
        hw4 hw4Var = this.e.a.b;
        float f = hw4Var.f;
        float f2 = (1.0f - fArr[0]) * 360.0f;
        if (this.d) {
            i = 1;
        } else {
            i = -1;
        }
        hw4Var.f = (f2 * i) + f;
        this.e.a.b.b();
        xk5 xk5Var = this.e;
        xk5Var.a(xk5Var.a.b.l);
        this.e.a.j(750L);
    }
}
