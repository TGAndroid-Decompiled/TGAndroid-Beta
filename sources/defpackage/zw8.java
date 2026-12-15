package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class zw8 extends AnimatorListenerAdapter {
    public final byte a;
    public final dx8 b;

    public zw8(dx8 dx8Var, byte b) {
        this.a = b;
        this.b = dx8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dx8 dx8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (dx8Var.getParent() != null) {
                    ((ViewGroup) dx8Var.getParent()).removeView(dx8Var);
                    return;
                }
                return;
            case 1:
                if (dx8Var.getParent() != null) {
                    ((ViewGroup) dx8Var.getParent()).removeView(dx8Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (dx8Var.getParent() != null) {
                    ((ViewGroup) dx8Var.getParent()).removeView(dx8Var);
                    return;
                }
                return;
        }
    }
}
