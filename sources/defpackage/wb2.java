package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wb2 extends AnimatorListenerAdapter {
    public final yc2 a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final cc2 f;

    public wb2(cc2 cc2Var, yc2 yc2Var, float f, float f2, float f3, float f4) {
        this.f = cc2Var;
        this.a = yc2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        yc2 yc2Var = this.a;
        yc2Var.getTransitionParams().e();
        yc2Var.getPhotoImage().i0(this.b, this.c, this.d, this.e);
        ab2 ab2Var = this.f.P;
        if (ab2Var != null) {
            ab2Var.h.setAlpha(1.0f);
        }
        yc2Var.invalidate();
    }
}
