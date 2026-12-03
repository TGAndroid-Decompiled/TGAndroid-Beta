package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wv4 extends AnimatorListenerAdapter {
    public final byte a;
    public final zv4 b;

    public wv4(zv4 zv4Var, byte b) {
        this.a = b;
        this.b = zv4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zv4 zv4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                zv4Var.b.d = 0.0f;
                zv4Var.e0 = null;
                zv4Var.j(zv4Var.M);
                return;
            case 1:
                super.onAnimationEnd(animator);
                zv4Var.b.d = 0.0f;
                zv4Var.e0 = null;
                zv4Var.j(zv4Var.M);
                return;
            case 2:
                super.onAnimationEnd(animator);
                zv4Var.b.d = 0.0f;
                zv4Var.e0 = null;
                zv4Var.j(zv4Var.M);
                return;
            default:
                super.onAnimationEnd(animator);
                zv4Var.b.d = 0.0f;
                zv4Var.e0 = null;
                zv4Var.j(zv4Var.M);
                return;
        }
    }
}
