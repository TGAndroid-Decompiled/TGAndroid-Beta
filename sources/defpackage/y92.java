package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class y92 extends AnimatorListenerAdapter {
    public final byte a;
    public final z92 b;

    public y92(z92 z92Var, byte b) {
        this.a = b;
        this.b = z92Var;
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
        z92 z92Var = this.b;
        switch (b) {
            case 0:
                if (z92Var.R == animator) {
                    z92Var.getSubtitleTextView().setVisibility(4);
                    z92Var.R = null;
                    return;
                }
                return;
            default:
                z92Var.R = null;
                return;
        }
    }
}
