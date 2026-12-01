package defpackage;

import android.animation.AnimatorSet;
public final class yr0 implements Runnable {
    public final byte a;
    public final cs0 b;
    public final AnimatorSet c;

    public yr0(cs0 cs0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = cs0Var;
        this.c = animatorSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        cs0 cs0Var = this.b;
        switch (b) {
            case 0:
                cs0Var.c.postOnAnimation(new yr0(cs0Var, animatorSet, (byte) 1));
                return;
            default:
                if (cs0Var.y == animatorSet) {
                    animatorSet.start();
                    return;
                }
                return;
        }
    }
}
