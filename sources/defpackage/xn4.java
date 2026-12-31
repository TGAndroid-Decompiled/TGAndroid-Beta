package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xn4 extends AnimatorListenerAdapter {
    public final byte a;
    public final do4 b;

    public xn4(do4 do4Var, byte b) {
        this.a = b;
        this.b = do4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        do4 do4Var = this.b;
        switch (b) {
            case 0:
                do4Var.a.c(false, true);
                return;
            default:
                do4Var.z = null;
                return;
        }
    }
}
