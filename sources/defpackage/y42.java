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
                kn4 kn4Var = z42Var.b;
                kn4Var.setAlpha(1.0f);
                zc9.w0(kn4Var);
                ((b52) z42Var.d).Y.K.removeView(kn4Var);
                return;
        }
    }

    public y42(z42 z42Var, zc9 zc9Var) {
        this.b = z42Var;
    }
}
