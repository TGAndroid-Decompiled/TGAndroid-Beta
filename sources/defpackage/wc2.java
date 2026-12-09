package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class wc2 extends AnimatorListenerAdapter {
    public final byte a;
    public final he3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final zc2 e;

    public wc2(zc2 zc2Var, he3 he3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = zc2Var;
        this.b = he3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        zc2 zc2Var = this.e;
        he3 he3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof vd2) {
                    ((vd2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (zc2Var.B.remove(he3Var.a)) {
                    zc2Var.d(he3Var.a);
                    zc2Var.G();
                    return;
                }
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof vd2) {
                    ((vd2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (zc2Var.B.remove(he3Var.b)) {
                    zc2Var.d(he3Var.b);
                    zc2Var.G();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ig9 ig9Var = this.b.a;
                return;
            default:
                ig9 ig9Var2 = this.b.b;
                return;
        }
    }
}
