package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class y72 extends AnimatorListenerAdapter {
    public final byte a;
    public final q82 b;

    public y72(q82 q82Var, byte b) {
        this.a = b;
        this.b = q82Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q82 q82Var = this.b;
        switch (b) {
            case 0:
                q82Var.Q.setTranslationY(0.0f);
                return;
            case 1:
                q82Var.Q.setTranslationY(0.0f);
                return;
            default:
                q82Var.r1 = false;
                q82Var.Q.setTranslationY(0.0f);
                q82Var.p0();
                return;
        }
    }
}
