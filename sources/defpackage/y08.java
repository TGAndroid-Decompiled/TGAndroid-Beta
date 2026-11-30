package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class y08 extends AnimatorListenerAdapter {
    public final byte a;
    public final z08 b;

    public y08(z08 z08Var, byte b) {
        this.a = b;
        this.b = z08Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z08 z08Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) z08Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    z08Var.e = null;
                    return;
                }
                return;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) z08Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    z08Var.e = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) z08Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    z08Var.e = null;
                    return;
                }
                return;
        }
    }
}
