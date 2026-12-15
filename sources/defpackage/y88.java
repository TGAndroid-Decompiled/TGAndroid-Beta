package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class y88 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final r98 c;

    public y88(r98 r98Var, boolean z, byte b) {
        this.a = b;
        this.c = r98Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        r98 r98Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = r98Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    r98Var.N = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = r98Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    r98Var.N = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        r98 r98Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = r98Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        r98Var.O.setVisibility(4);
                        return;
                    } else {
                        r98Var.M.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = r98Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        r98Var.Q.setVisibility(4);
                        return;
                    } else {
                        r98Var.P.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
