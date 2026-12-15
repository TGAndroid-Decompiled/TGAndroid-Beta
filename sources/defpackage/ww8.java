package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class ww8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ax8 b;

    public ww8(ax8 ax8Var, byte b) {
        this.a = b;
        this.b = ax8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ax8 ax8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (ax8Var.getParent() != null) {
                    ((ViewGroup) ax8Var.getParent()).removeView(ax8Var);
                    return;
                }
                return;
            case 1:
                if (ax8Var.getParent() != null) {
                    ((ViewGroup) ax8Var.getParent()).removeView(ax8Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (ax8Var.getParent() != null) {
                    ((ViewGroup) ax8Var.getParent()).removeView(ax8Var);
                    return;
                }
                return;
        }
    }
}
