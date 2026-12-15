package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class zc2 extends AnimatorListenerAdapter {
    public final byte a;
    public final te3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final cd2 e;

    public zc2(cd2 cd2Var, te3 te3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = cd2Var;
        this.b = te3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        cd2 cd2Var = this.e;
        te3 te3Var = this.b;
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
                if (cd2Var.B.remove(te3Var.a)) {
                    cd2Var.d(te3Var.a);
                    cd2Var.G();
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
                if (cd2Var.B.remove(te3Var.b)) {
                    cd2Var.d(te3Var.b);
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
                bh9 bh9Var = this.b.a;
                return;
            default:
                bh9 bh9Var2 = this.b.b;
                return;
        }
    }
}
