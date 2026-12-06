package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x20 extends AnimatorListenerAdapter {
    public final byte a;
    public final l30 b;

    public x20(l30 l30Var, byte b) {
        this.a = b;
        this.b = l30Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                this.b.r2 = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l30 l30Var = this.b;
        switch (b) {
            case 0:
                l30Var.b2 = false;
                return;
            case 1:
                l30Var.X1.setVisibility(4);
                l30Var.Y1.setImageBitmap(null);
                l30Var.b2 = false;
                return;
            default:
                return;
        }
    }

    private final void a(Animator animator) {
    }
}
