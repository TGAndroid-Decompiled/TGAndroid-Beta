package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ze2 extends AnimatorListenerAdapter {
    public final dg2 a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final ff2 f;

    public ze2(ff2 ff2Var, dg2 dg2Var, float f, float f2, float f3, float f4) {
        this.f = ff2Var;
        this.a = dg2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        dg2 dg2Var = this.a;
        dg2Var.getTransitionParams().e();
        dg2Var.getPhotoImage().h0(this.b, this.c, this.d, this.e);
        ce2 ce2Var = this.f.P;
        if (ce2Var != null) {
            ce2Var.h.setAlpha(1.0f);
        }
        dg2Var.invalidate();
    }
}
