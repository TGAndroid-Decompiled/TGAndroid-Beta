package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x92 extends AnimatorListenerAdapter {
    public final byte a;
    public final y92 b;

    public x92(y92 y92Var, byte b) {
        this.a = b;
        this.b = y92Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.R = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y92 y92Var = this.b;
        switch (b) {
            case 0:
                if (y92Var.R == animator) {
                    y92Var.getSubtitleTextView().setVisibility(4);
                    y92Var.R = null;
                    return;
                }
                return;
            default:
                y92Var.R = null;
                return;
        }
    }
}
