package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zy7 extends AnimatorListenerAdapter {
    public final byte a;
    public final mz7 b;

    public zy7(mz7 mz7Var, byte b) {
        this.a = b;
        this.b = mz7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mz7 mz7Var = this.b;
        switch (b) {
            case 0:
                mz7Var.R1 = 0.0f;
                mz7Var.P1.setAlpha(1.0f);
                mz7Var.P1.setVisibility(8);
                mz7Var.P1.k();
                return;
            case 1:
                mz7Var.j2.setTranslationY(0.0f);
                return;
            default:
                mz7Var.m2 = false;
                mz7Var.j2.setTranslationY(0.0f);
                mz7Var.t0();
                return;
        }
    }
}
