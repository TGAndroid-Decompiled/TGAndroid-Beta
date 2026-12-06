package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class zd3 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final ef9 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final ee3 e;

    public zd3(ee3 ee3Var, ef9 ef9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = ee3Var;
        this.b = ef9Var;
        this.d = viewPropertyAnimator;
        this.c = view;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                View view = this.c;
                view.setAlpha(1.0f);
                if (this.e.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ef9 ef9Var = this.b;
        ee3 ee3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                View view = this.c;
                view.setAlpha(1.0f);
                if (ee3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                ee3Var.Q();
                ee3Var.d(ef9Var);
                ee3Var.A.remove(ef9Var);
                ee3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                ee3Var.M();
                ee3Var.u(ef9Var);
                ee3Var.y.remove(ef9Var);
                ee3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
    }

    public zd3(ee3 ee3Var, ef9 ef9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = ee3Var;
        this.b = ef9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
