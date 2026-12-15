package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class y46 extends AnimatorListenerAdapter {
    public final byte a;
    public final h56 b;

    public y46(h56 h56Var, byte b) {
        this.a = b;
        this.b = h56Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        h56 h56Var = this.b;
        switch (b) {
            case 0:
                h56Var.K1.setTranslationY(0.0f);
                return;
            default:
                h56Var.N1 = false;
                h56Var.K1.setTranslationY(0.0f);
                h56Var.d0();
                return;
        }
    }
}
