package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class z78 extends AnimatorListenerAdapter {
    public final byte a;
    public final a88 b;

    public z78(a88 a88Var, byte b) {
        this.a = b;
        this.b = a88Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a88 a88Var = this.b;
        switch (b) {
            case 0:
                a88Var.K = null;
                a88Var.f.f(new kv7(this, (byte) 13));
                return;
            default:
                a88Var.f.f(new kv7(this, (byte) 14));
                return;
        }
    }
}
