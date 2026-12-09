package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zj4 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final i52 b;

    public zj4(i52 i52Var) {
        this.b = i52Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i52 i52Var = this.b;
        switch (b) {
            case 0:
                ((kk4) i52Var.d).m0.e();
                return;
            default:
                bo4 bo4Var = i52Var.b;
                bo4Var.setAlpha(1.0f);
                tf9.w0(bo4Var);
                ((kk4) i52Var.d).b.removeView(bo4Var);
                return;
        }
    }

    public zj4(i52 i52Var, tf9 tf9Var) {
        this.b = i52Var;
    }
}
