package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class w08 extends AnimatorListenerAdapter {
    public final byte a;
    public final i18 b;

    public w08(i18 i18Var, byte b) {
        this.a = b;
        this.b = i18Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i18 i18Var = this.b;
        switch (b) {
            case 0:
                i18Var.R1 = 0.0f;
                i18Var.P1.setAlpha(1.0f);
                i18Var.P1.setVisibility(8);
                i18Var.P1.k();
                return;
            case 1:
                i18Var.j2.setTranslationY(0.0f);
                return;
            default:
                i18Var.m2 = false;
                i18Var.j2.setTranslationY(0.0f);
                i18Var.t0();
                return;
        }
    }
}
