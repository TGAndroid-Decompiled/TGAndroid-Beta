package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class z92 extends AnimatorListenerAdapter {
    public final byte a;
    public final aa2 b;

    public z92(aa2 aa2Var, byte b) {
        this.a = b;
        this.b = aa2Var;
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
        aa2 aa2Var = this.b;
        switch (b) {
            case 0:
                if (aa2Var.R == animator) {
                    aa2Var.getSubtitleTextView().setVisibility(4);
                    aa2Var.R = null;
                    return;
                }
                return;
            default:
                aa2Var.R = null;
                return;
        }
    }
}
