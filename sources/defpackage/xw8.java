package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class xw8 extends AnimatorListenerAdapter {
    public final byte a;
    public final bx8 b;

    public xw8(bx8 bx8Var, byte b) {
        this.a = b;
        this.b = bx8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bx8 bx8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (bx8Var.getParent() != null) {
                    ((ViewGroup) bx8Var.getParent()).removeView(bx8Var);
                    return;
                }
                return;
            case 1:
                if (bx8Var.getParent() != null) {
                    ((ViewGroup) bx8Var.getParent()).removeView(bx8Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (bx8Var.getParent() != null) {
                    ((ViewGroup) bx8Var.getParent()).removeView(bx8Var);
                    return;
                }
                return;
        }
    }
}
