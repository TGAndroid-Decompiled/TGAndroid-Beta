package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class w92 extends AnimatorListenerAdapter {
    public final byte a;
    public final oa2 b;

    public w92(oa2 oa2Var, byte b) {
        this.a = b;
        this.b = oa2Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oa2 oa2Var = this.b;
        switch (b) {
            case 0:
                oa2Var.T.setTranslationY(0.0f);
                return;
            case 1:
                oa2Var.T.setTranslationY(0.0f);
                return;
            default:
                oa2Var.u1 = false;
                oa2Var.T.setTranslationY(0.0f);
                oa2Var.p0();
                return;
        }
    }
}
