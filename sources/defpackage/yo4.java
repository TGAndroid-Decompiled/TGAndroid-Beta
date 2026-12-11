package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yo4 extends AnimatorListenerAdapter {
    public final byte a;
    public final ep4 b;

    public yo4(ep4 ep4Var, byte b) {
        this.a = b;
        this.b = ep4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ep4 ep4Var = this.b;
        switch (b) {
            case 0:
                ep4Var.a.c(false, true);
                return;
            default:
                ep4Var.y = null;
                return;
        }
    }
}
