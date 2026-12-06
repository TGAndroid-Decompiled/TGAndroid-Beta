package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xe8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ze8 b;

    public xe8(ze8 ze8Var, byte b) {
        this.a = b;
        this.b = ze8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ze8 ze8Var = this.b;
        switch (b) {
            case 0:
                ze8Var.s = null;
                return;
            default:
                ze8Var.w = null;
                return;
        }
    }
}
