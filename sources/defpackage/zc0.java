package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zc0 extends AnimatorListenerAdapter {
    public final byte a;
    public final ld0 b;

    public zc0(ld0 ld0Var, byte b) {
        this.a = b;
        this.b = ld0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        ld0 ld0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ld0Var.f = false;
                return;
            default:
                if (ld0Var.J) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ld0Var.w0(false, f);
                ld0Var.J = false;
                return;
        }
    }
}
