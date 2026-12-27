package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zo8 extends AnimatorListenerAdapter {
    public final byte a;
    public final bp8 b;

    public zo8(bp8 bp8Var, byte b) {
        this.a = b;
        this.b = bp8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bp8 bp8Var = this.b;
        switch (b) {
            case 0:
                bp8Var.s = null;
                return;
            default:
                bp8Var.w = null;
                return;
        }
    }
}
