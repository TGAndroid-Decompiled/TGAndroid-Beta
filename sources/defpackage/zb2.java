package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class zb2 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final View b;
    public final xa9 c;
    public final fc2 d;

    public zb2(fc2 fc2Var, xa9 xa9Var, View view) {
        this.d = fc2Var;
        this.c = xa9Var;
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
        xa9 xa9Var = this.c;
        fc2 fc2Var = this.d;
        View view = this.b;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setTranslationY(0.0f);
                view.setTranslationY(0.0f);
                if (fc2Var.y.remove(xa9Var)) {
                    fc2Var.u(xa9Var);
                    fc2Var.G();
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
                if (fc2Var.A.remove(xa9Var)) {
                    fc2Var.d(xa9Var);
                    fc2Var.G();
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

    public zb2(fc2 fc2Var, View view, xa9 xa9Var) {
        this.d = fc2Var;
        this.b = view;
        this.c = xa9Var;
    }

    private final void a(Animator animator) {
    }
}
