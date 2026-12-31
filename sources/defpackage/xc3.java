package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class xc3 extends AnimatorListenerAdapter {
    public final byte a;
    public final yc3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final ad3 e;

    public xc3(ad3 ad3Var, yc3 yc3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = ad3Var;
        this.b = yc3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ad3 ad3Var = this.e;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        yc3 yc3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (ad3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                rc9 rc9Var = yc3Var.a;
                ad3Var.O();
                ad3Var.d(yc3Var.a);
                ad3Var.B.remove(yc3Var.a);
                ad3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (ad3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                rc9 rc9Var2 = yc3Var.b;
                ad3Var.O();
                ad3Var.d(yc3Var.b);
                ad3Var.B.remove(yc3Var.b);
                ad3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                rc9 rc9Var = this.b.a;
                return;
            default:
                rc9 rc9Var2 = this.b.b;
                return;
        }
    }
}
