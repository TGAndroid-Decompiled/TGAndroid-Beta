package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wl5 extends AnimatorListenerAdapter {
    public final float[] a;
    public final float b;
    public final float c;
    public final boolean d;
    public final xl5 e;

    public wl5(xl5 xl5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = xl5Var;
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
        this.e.a.b.l = bm.U1(this.b, this.c, 1.0f);
        zw4 zw4Var = this.e.a.b;
        float f = zw4Var.f;
        float f2 = (1.0f - fArr[0]) * 360.0f;
        if (this.d) {
            i = 1;
        } else {
            i = -1;
        }
        zw4Var.f = (f2 * i) + f;
        this.e.a.b.b();
        xl5 xl5Var = this.e;
        xl5Var.a(xl5Var.a.b.l);
        this.e.a.j(750L);
    }
}
