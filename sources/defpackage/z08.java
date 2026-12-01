package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class z08 extends AnimatorListenerAdapter {
    public final byte a;
    public final l18 b;

    public z08(l18 l18Var, byte b) {
        this.a = b;
        this.b = l18Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l18 l18Var = this.b;
        switch (b) {
            case 0:
                l18Var.R1 = 0.0f;
                l18Var.P1.setAlpha(1.0f);
                l18Var.P1.setVisibility(8);
                l18Var.P1.k();
                return;
            case 1:
                l18Var.j2.setTranslationY(0.0f);
                return;
            default:
                l18Var.m2 = false;
                l18Var.j2.setTranslationY(0.0f);
                l18Var.t0();
                return;
        }
    }
}
