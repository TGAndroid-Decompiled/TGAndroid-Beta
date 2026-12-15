package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xg5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ch5 b;

    public xg5(ch5 ch5Var, byte b) {
        this.a = b;
        this.b = ch5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ch5 ch5Var = this.b;
        switch (b) {
            case 0:
                ch5Var.b.setVisibility(8);
                ch5Var.F = false;
                ch5Var.G = 0.0f;
                return;
            default:
                ch5Var.e.setVisibility(8);
                return;
        }
    }
}
