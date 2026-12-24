package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class z68 extends AnimatorListenerAdapter {
    public final byte a;
    public final l78 b;

    public z68(l78 l78Var, byte b) {
        this.a = b;
        this.b = l78Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l78 l78Var = this.b;
        switch (b) {
            case 0:
                l78Var.E1 = 0.0f;
                l78Var.C1.setAlpha(1.0f);
                l78Var.C1.setVisibility(8);
                l78Var.C1.k();
                return;
            case 1:
                l78Var.W1.setTranslationY(0.0f);
                return;
            default:
                l78Var.Z1 = false;
                l78Var.W1.setTranslationY(0.0f);
                l78Var.n0();
                return;
        }
    }
}
