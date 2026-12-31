package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zu9 extends AnimatorListenerAdapter {
    public final byte a;
    public final ev9 b;

    public zu9(ev9 ev9Var, byte b) {
        this.a = b;
        this.b = ev9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ev9 ev9Var = this.b;
        switch (b) {
            case 0:
                ev9Var.b0 = null;
                return;
            case 1:
                ev9Var.Y = null;
                return;
            default:
                ev9Var.s0 = null;
                return;
        }
    }
}
