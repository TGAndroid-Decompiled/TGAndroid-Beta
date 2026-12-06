package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class z26 extends AnimatorListenerAdapter {
    public final byte a;
    public final i36 b;

    public z26(i36 i36Var, byte b) {
        this.a = b;
        this.b = i36Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i36 i36Var = this.b;
        switch (b) {
            case 0:
                i36Var.J1.setTranslationY(0.0f);
                return;
            default:
                i36Var.M1 = false;
                i36Var.J1.setTranslationY(0.0f);
                i36Var.d0();
                return;
        }
    }
}
