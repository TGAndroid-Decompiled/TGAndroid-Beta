package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zg8 extends AnimatorListenerAdapter {
    public final byte a;
    public final bh8 b;

    public zg8(bh8 bh8Var, byte b) {
        this.a = b;
        this.b = bh8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bh8 bh8Var = this.b;
        switch (b) {
            case 0:
                bh8Var.s = null;
                return;
            default:
                bh8Var.w = null;
                return;
        }
    }
}
