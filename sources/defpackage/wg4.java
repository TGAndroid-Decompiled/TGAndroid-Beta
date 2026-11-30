package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wg4 extends AnimatorListenerAdapter {
    public final byte a;
    public final ch4 b;

    public wg4(ch4 ch4Var, byte b) {
        this.a = b;
        this.b = ch4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ch4 ch4Var = this.b;
        switch (b) {
            case 0:
                if (ch4Var.D0 == animator) {
                    ch4Var.D0 = null;
                    return;
                }
                return;
            default:
                ch4Var.W = ch4Var.e0;
                ch4Var.d0 = ch4Var.h0;
                ch4Var.a0 = ch4Var.f0;
                ch4Var.b0 = ch4Var.g0;
                ch4Var.e0 = -1;
                ch4Var.f0 = -1;
                ch4Var.g0 = -1;
                ch4Var.h0 = -1;
                return;
        }
    }
}
