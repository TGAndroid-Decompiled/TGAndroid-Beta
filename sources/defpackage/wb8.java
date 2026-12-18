package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wb8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ic8 b;

    public wb8(ic8 ic8Var, byte b) {
        this.a = b;
        this.b = ic8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ic8 ic8Var = this.b;
        switch (b) {
            case 0:
                ic8Var.F1 = 0.0f;
                ic8Var.D1.setAlpha(1.0f);
                ic8Var.D1.setVisibility(8);
                ic8Var.D1.k();
                return;
            case 1:
                ic8Var.X1.setTranslationY(0.0f);
                return;
            default:
                ic8Var.a2 = false;
                ic8Var.X1.setTranslationY(0.0f);
                ic8Var.n0();
                return;
        }
    }
}
