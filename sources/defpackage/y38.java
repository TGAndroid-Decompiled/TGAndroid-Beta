package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class y38 extends AnimatorListenerAdapter {
    public final byte a;
    public final z38 b;

    public y38(z38 z38Var, byte b) {
        this.a = b;
        this.b = z38Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z38 z38Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) z38Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    z38Var.e = null;
                    return;
                }
                return;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) z38Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    z38Var.e = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) z38Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    z38Var.e = null;
                    return;
                }
                return;
        }
    }
}
