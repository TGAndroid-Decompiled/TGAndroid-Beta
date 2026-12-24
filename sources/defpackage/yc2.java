package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class yc2 extends AnimatorListenerAdapter {
    public final byte a;
    public final oe3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final bd2 e;

    public yc2(bd2 bd2Var, oe3 oe3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = bd2Var;
        this.b = oe3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        bd2 bd2Var = this.e;
        oe3 oe3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof yd2) {
                    ((yd2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (bd2Var.B.remove(oe3Var.a)) {
                    bd2Var.d(oe3Var.a);
                    bd2Var.G();
                    return;
                }
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof yd2) {
                    ((yd2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (bd2Var.B.remove(oe3Var.b)) {
                    bd2Var.d(oe3Var.b);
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
                cj9 cj9Var = this.b.a;
                return;
            default:
                cj9 cj9Var2 = this.b.b;
                return;
        }
    }
}
