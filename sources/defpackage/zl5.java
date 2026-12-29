package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zl5 extends AnimatorListenerAdapter {
    public final float[] a;
    public final float b;
    public final float c;
    public final boolean d;
    public final am5 e;

    public zl5(am5 am5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = am5Var;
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
        this.e.a.b.l = nm.V1(this.b, this.c, 1.0f);
        by4 by4Var = this.e.a.b;
        float f = by4Var.f;
        float f2 = (1.0f - fArr[0]) * 360.0f;
        if (this.d) {
            i = 1;
        } else {
            i = -1;
        }
        by4Var.f = (f2 * i) + f;
        this.e.a.b.b();
        am5 am5Var = this.e;
        am5Var.a(am5Var.a.b.l);
        this.e.a.j(750L);
    }
}
