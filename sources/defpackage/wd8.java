package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wd8 extends AnimatorListenerAdapter {
    public final byte a;
    public final zd8 b;

    public wd8(zd8 zd8Var, byte b) {
        this.a = b;
        this.b = zd8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zd8 zd8Var = this.b;
        switch (b) {
            case 0:
                zd8Var.s1 = null;
                return;
            default:
                zd8Var.t1 = null;
                return;
        }
    }
}
