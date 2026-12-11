package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class z38 extends AnimatorListenerAdapter {
    public final byte a;
    public final m48 b;

    public z38(m48 m48Var, byte b) {
        this.a = b;
        this.b = m48Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m48 m48Var = this.b;
        switch (b) {
            case 0:
                m48Var.B1 = 0.0f;
                m48Var.z1.setAlpha(1.0f);
                m48Var.z1.setVisibility(8);
                m48Var.z1.k();
                return;
            case 1:
                m48Var.T1.setTranslationY(0.0f);
                return;
            default:
                m48Var.W1 = false;
                m48Var.T1.setTranslationY(0.0f);
                m48Var.n0();
                return;
        }
    }
}
