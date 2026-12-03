package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class x38 extends AnimatorListenerAdapter {
    public final byte a;
    public final y38 b;

    public x38(y38 y38Var, byte b) {
        this.a = b;
        this.b = y38Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y38 y38Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) y38Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    y38Var.e = null;
                    return;
                }
                return;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) y38Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    y38Var.e = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) y38Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    y38Var.e = null;
                    return;
                }
                return;
        }
    }
}
