package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class yu8 extends AnimatorListenerAdapter {
    public final byte a;
    public final cv8 b;

    public yu8(cv8 cv8Var, byte b) {
        this.a = b;
        this.b = cv8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cv8 cv8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (cv8Var.getParent() != null) {
                    ((ViewGroup) cv8Var.getParent()).removeView(cv8Var);
                    return;
                }
                return;
            case 1:
                if (cv8Var.getParent() != null) {
                    ((ViewGroup) cv8Var.getParent()).removeView(cv8Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (cv8Var.getParent() != null) {
                    ((ViewGroup) cv8Var.getParent()).removeView(cv8Var);
                    return;
                }
                return;
        }
    }
}
