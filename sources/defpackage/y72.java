package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class y72 extends AnimatorListenerAdapter {
    public final byte a;
    public final p82 b;

    public y72(p82 p82Var, byte b) {
        this.a = b;
        this.b = p82Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p82 p82Var = this.b;
        switch (b) {
            case 0:
                p82Var.Q.setTranslationY(0.0f);
                return;
            case 1:
                p82Var.Q.setTranslationY(0.0f);
                return;
            default:
                p82Var.r1 = false;
                p82Var.Q.setTranslationY(0.0f);
                p82Var.o0();
                return;
        }
    }
}
