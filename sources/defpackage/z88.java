package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class z88 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final s98 c;

    public z88(s98 s98Var, boolean z, byte b) {
        this.a = b;
        this.c = s98Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        s98 s98Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = s98Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    s98Var.N = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = s98Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    s98Var.N = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        s98 s98Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = s98Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        s98Var.O.setVisibility(4);
                        return;
                    } else {
                        s98Var.M.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = s98Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        s98Var.Q.setVisibility(4);
                        return;
                    } else {
                        s98Var.P.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
