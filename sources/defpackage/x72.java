package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x72 extends AnimatorListenerAdapter {
    public final byte a;
    public final p82 b;

    public x72(p82 p82Var, byte b) {
        this.a = b;
        this.b = p82Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p82 p82Var = this.b;
        switch (b) {
            case 0:
                p82Var.T.setTranslationY(0.0f);
                return;
            case 1:
                p82Var.T.setTranslationY(0.0f);
                return;
            default:
                p82Var.u1 = false;
                p82Var.T.setTranslationY(0.0f);
                p82Var.p0();
                return;
        }
    }
}
