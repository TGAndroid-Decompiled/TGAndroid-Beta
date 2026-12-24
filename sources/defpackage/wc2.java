package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class wc2 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final View b;
    public final cj9 c;
    public final bd2 d;

    public wc2(bd2 bd2Var, cj9 cj9Var, View view) {
        this.d = bd2Var;
        this.c = cj9Var;
        this.b = view;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.setAlpha(1.0f);
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cj9 cj9Var = this.c;
        bd2 bd2Var = this.d;
        View view = this.b;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setTranslationY(0.0f);
                view.setTranslationY(0.0f);
                if (bd2Var.y.remove(cj9Var)) {
                    bd2Var.u(cj9Var);
                    bd2Var.G();
                    return;
                }
                return;
            default:
                animator.removeAllListeners();
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                if (bd2Var.A.remove(cj9Var)) {
                    bd2Var.d(cj9Var);
                    bd2Var.G();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public wc2(bd2 bd2Var, View view, cj9 cj9Var) {
        this.d = bd2Var;
        this.b = view;
        this.c = cj9Var;
    }

    private final void a(Animator animator) {
    }
}
