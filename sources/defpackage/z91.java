package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.SparseArray;
public final class z91 extends AnimatorListenerAdapter {
    public final ca1 a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;
    public final boolean f;
    public final aa1 h;

    public z91(aa1 aa1Var, ca1 ca1Var, float f, float f2, float f3, int i, boolean z) {
        this.h = aa1Var;
        this.a = ca1Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = i;
        this.f = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        float f = this.b;
        ca1 ca1Var = this.a;
        ca1Var.a = f;
        ca1Var.b = this.c;
        ca1Var.c = this.d;
        this.h.invalidate();
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        aa1 aa1Var = this.h;
        SparseArray sparseArray = aa1Var.w;
        int i = this.e;
        sparseArray.remove(i);
        if (!this.f) {
            aa1Var.x.remove(i);
        }
    }
}
