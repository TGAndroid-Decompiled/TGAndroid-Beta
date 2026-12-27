package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class y71 extends AnimatorListenerAdapter {
    public final byte a;
    public final z71 b;

    public y71(z71 z71Var, byte b) {
        this.a = b;
        this.b = z71Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z71 z71Var = this.b;
        switch (b) {
            case 0:
                z71Var.Q = false;
                z71Var.e.t(null, false, true);
                return;
            default:
                z71Var.a0 = 1.0f;
                z71Var.invalidate();
                return;
        }
    }
}
