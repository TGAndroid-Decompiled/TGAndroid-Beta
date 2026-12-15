package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wc2 extends AnimatorListenerAdapter {
    public final yd2 a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final cd2 f;

    public wc2(cd2 cd2Var, yd2 yd2Var, float f, float f2, float f3, float f4) {
        this.f = cd2Var;
        this.a = yd2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        yd2 yd2Var = this.a;
        yd2Var.getTransitionParams().e();
        yd2Var.getPhotoImage().i0(this.b, this.c, this.d, this.e);
        zb2 zb2Var = this.f.P;
        if (zb2Var != null) {
            zb2Var.h.setAlpha(1.0f);
        }
        yd2Var.invalidate();
    }
}
