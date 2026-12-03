package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class z42 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final a52 b;

    public z42(a52 a52Var) {
        this.b = a52Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a52 a52Var = this.b;
        switch (b) {
            case 0:
                ((c52) a52Var.d).V.e();
                return;
            default:
                mn4 mn4Var = a52Var.b;
                mn4Var.setAlpha(1.0f);
                ad9.w0(mn4Var);
                ((c52) a52Var.d).Y.K.removeView(mn4Var);
                return;
        }
    }

    public z42(a52 a52Var, ad9 ad9Var) {
        this.b = a52Var;
    }
}
