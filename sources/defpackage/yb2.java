package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yb2 extends AnimatorListenerAdapter {
    public final bd2 a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final fc2 f;

    public yb2(fc2 fc2Var, bd2 bd2Var, float f, float f2, float f3, float f4) {
        this.f = fc2Var;
        this.a = bd2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        bd2 bd2Var = this.a;
        bd2Var.getTransitionParams().e();
        bd2Var.getPhotoImage().i0(this.b, this.c, this.d, this.e);
        cb2 cb2Var = this.f.P;
        if (cb2Var != null) {
            cb2Var.h.setAlpha(1.0f);
        }
        bd2Var.invalidate();
    }
}
