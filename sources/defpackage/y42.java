package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class y42 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final z42 b;

    public y42(z42 z42Var) {
        this.b = z42Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z42 z42Var = this.b;
        switch (b) {
            case 0:
                ((b52) z42Var.d).V.e();
                return;
            default:
                vn4 vn4Var = z42Var.b;
                vn4Var.setAlpha(1.0f);
                fe9.w0(vn4Var);
                ((b52) z42Var.d).Y.K.removeView(vn4Var);
                return;
        }
    }

    public y42(z42 z42Var, fe9 fe9Var) {
        this.b = z42Var;
    }
}
