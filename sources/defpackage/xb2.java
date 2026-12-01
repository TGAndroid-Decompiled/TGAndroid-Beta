package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class xb2 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final View b;
    public final vc9 c;
    public final cc2 d;

    public xb2(cc2 cc2Var, vc9 vc9Var, View view) {
        this.d = cc2Var;
        this.c = vc9Var;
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
        vc9 vc9Var = this.c;
        cc2 cc2Var = this.d;
        View view = this.b;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setTranslationY(0.0f);
                view.setTranslationY(0.0f);
                if (cc2Var.y.remove(vc9Var)) {
                    cc2Var.u(vc9Var);
                    cc2Var.G();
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
                if (cc2Var.A.remove(vc9Var)) {
                    cc2Var.d(vc9Var);
                    cc2Var.G();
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

    public xb2(cc2 cc2Var, View view, vc9 vc9Var) {
        this.d = cc2Var;
        this.b = view;
        this.c = vc9Var;
    }

    private final void a(Animator animator) {
    }
}
