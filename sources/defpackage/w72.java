package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class w72 extends AnimatorListenerAdapter {
    public final byte a;
    public final o82 b;

    public w72(o82 o82Var, byte b) {
        this.a = b;
        this.b = o82Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o82 o82Var = this.b;
        switch (b) {
            case 0:
                o82Var.T.setTranslationY(0.0f);
                return;
            case 1:
                o82Var.T.setTranslationY(0.0f);
                return;
            default:
                o82Var.u1 = false;
                o82Var.T.setTranslationY(0.0f);
                o82Var.p0();
                return;
        }
    }
}
