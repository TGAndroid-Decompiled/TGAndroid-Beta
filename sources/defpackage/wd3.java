package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class wd3 extends AnimatorListenerAdapter {
    public final byte a;
    public final xd3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final zd3 e;

    public wd3(zd3 zd3Var, xd3 xd3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = zd3Var;
        this.b = xd3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zd3 zd3Var = this.e;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        xd3 xd3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (zd3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                pd9 pd9Var = xd3Var.a;
                zd3Var.O();
                zd3Var.d(xd3Var.a);
                zd3Var.B.remove(xd3Var.a);
                zd3Var.G();
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (zd3Var.A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                pd9 pd9Var2 = xd3Var.b;
                zd3Var.O();
                zd3Var.d(xd3Var.b);
                zd3Var.B.remove(xd3Var.b);
                zd3Var.G();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                pd9 pd9Var = this.b.a;
                return;
            default:
                pd9 pd9Var2 = this.b.b;
                return;
        }
    }
}
