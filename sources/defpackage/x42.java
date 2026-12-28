package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x42 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final y42 b;

    public x42(y42 y42Var) {
        this.b = y42Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y42 y42Var = this.b;
        switch (b) {
            case 0:
                ((a52) y42Var.d).Y.e();
                return;
            default:
                kp4 kp4Var = y42Var.b;
                kp4Var.setAlpha(1.0f);
                vf9.w0(kp4Var);
                ((a52) y42Var.d).b0.N.removeView(kp4Var);
                return;
        }
    }

    public x42(y42 y42Var, vf9 vf9Var) {
        this.b = y42Var;
    }
}
