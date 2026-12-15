package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x58 extends AnimatorListenerAdapter {
    public final byte a;
    public final y58 b;

    public x58(y58 y58Var, byte b) {
        this.a = b;
        this.b = y58Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y58 y58Var = this.b;
        switch (b) {
            case 0:
                y58Var.K = null;
                y58Var.f.f(new e38(this, (byte) 1));
                return;
            default:
                y58Var.f.f(new e38(this, (byte) 2));
                return;
        }
    }
}
