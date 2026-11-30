package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vz7 extends AnimatorListenerAdapter {
    public final byte a;
    public final h08 b;

    public vz7(h08 h08Var, byte b) {
        this.a = b;
        this.b = h08Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        h08 h08Var = this.b;
        switch (b) {
            case 0:
                h08Var.R1 = 0.0f;
                h08Var.P1.setAlpha(1.0f);
                h08Var.P1.setVisibility(8);
                h08Var.P1.k();
                return;
            case 1:
                h08Var.j2.setTranslationY(0.0f);
                return;
            default:
                h08Var.m2 = false;
                h08Var.j2.setTranslationY(0.0f);
                h08Var.t0();
                return;
        }
    }
}
