package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wc0 extends AnimatorListenerAdapter {
    public final byte a;
    public final id0 b;

    public wc0(id0 id0Var, byte b) {
        this.a = b;
        this.b = id0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        id0 id0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                id0Var.f = false;
                return;
            default:
                if (id0Var.J) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                id0Var.w0(false, f);
                id0Var.J = false;
                return;
        }
    }
}
