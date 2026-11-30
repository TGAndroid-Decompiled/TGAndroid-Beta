package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xf6 extends AnimatorListenerAdapter {
    public final byte a;
    public final vi6 b;

    public xf6(vi6 vi6Var, byte b) {
        this.a = b;
        this.b = vi6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vi6 vi6Var = this.b;
        switch (b) {
            case 0:
                if (vi6Var.d == animator) {
                    vi6Var.d = null;
                    return;
                }
                return;
            default:
                vi6Var.c.setVisibility(8);
                if (vi6Var.d == animator) {
                    vi6Var.d = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.c.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
