package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wb5 extends AnimatorListenerAdapter {
    public final byte a;
    public final fe5 b;
    public final ed5 c;

    public wb5(ed5 ed5Var, fe5 fe5Var, byte b) {
        this.a = b;
        this.c = ed5Var;
        this.b = fe5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ed5 ed5Var = this.c;
        fe5 fe5Var = this.b;
        switch (b) {
            case 0:
                if (fe5Var.getParent() != null) {
                    ed5Var.b.removeView(fe5Var);
                    return;
                }
                return;
            default:
                if (fe5Var.getParent() != null) {
                    ed5Var.b.removeView(fe5Var);
                    return;
                }
                return;
        }
    }
}
