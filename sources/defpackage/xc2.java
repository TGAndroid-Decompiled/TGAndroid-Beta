package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class xc2 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final View b;
    public final hh9 c;
    public final cd2 d;

    public xc2(cd2 cd2Var, hh9 hh9Var, View view) {
        this.d = cd2Var;
        this.c = hh9Var;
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
        hh9 hh9Var = this.c;
        cd2 cd2Var = this.d;
        View view = this.b;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setTranslationY(0.0f);
                view.setTranslationY(0.0f);
                if (cd2Var.y.remove(hh9Var)) {
                    cd2Var.u(hh9Var);
                    cd2Var.G();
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
                if (cd2Var.A.remove(hh9Var)) {
                    cd2Var.d(hh9Var);
                    cd2Var.G();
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

    public xc2(cd2 cd2Var, View view, hh9 hh9Var) {
        this.d = cd2Var;
        this.b = view;
        this.c = hh9Var;
    }

    private final void a(Animator animator) {
    }
}
