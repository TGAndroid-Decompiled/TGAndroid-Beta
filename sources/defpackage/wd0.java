package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wd0 extends AnimatorListenerAdapter {
    public final byte a;
    public final ie0 b;

    public wd0(ie0 ie0Var, byte b) {
        this.a = b;
        this.b = ie0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        ie0 ie0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ie0Var.f = false;
                return;
            default:
                if (ie0Var.J) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ie0Var.x0(false, f);
                ie0Var.J = false;
                return;
        }
    }
}
