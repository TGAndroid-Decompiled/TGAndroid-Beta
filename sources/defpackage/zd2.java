package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zd2 extends AnimatorListenerAdapter {
    public final bf2 a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final fe2 f;

    public zd2(fe2 fe2Var, bf2 bf2Var, float f, float f2, float f3, float f4) {
        this.f = fe2Var;
        this.a = bf2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        bf2 bf2Var = this.a;
        bf2Var.getTransitionParams().e();
        bf2Var.getPhotoImage().h0(this.b, this.c, this.d, this.e);
        cd2 cd2Var = this.f.P;
        if (cd2Var != null) {
            cd2Var.h.setAlpha(1.0f);
        }
        bf2Var.invalidate();
    }
}
