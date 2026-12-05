package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x28 extends AnimatorListenerAdapter {
    public final byte a;
    public final j38 b;

    public x28(j38 j38Var, byte b) {
        this.a = b;
        this.b = j38Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                j38Var.V1 = 0.0f;
                j38Var.T1.setAlpha(1.0f);
                j38Var.T1.setVisibility(8);
                j38Var.T1.k();
                return;
            case 1:
                j38Var.n2.setTranslationY(0.0f);
                return;
            default:
                j38Var.q2 = false;
                j38Var.n2.setTranslationY(0.0f);
                j38Var.v0();
                return;
        }
    }
}
