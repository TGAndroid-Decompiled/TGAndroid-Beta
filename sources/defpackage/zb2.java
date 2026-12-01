package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class zb2 extends AnimatorListenerAdapter {
    public final byte a;
    public final dd3 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final cc2 e;

    public zb2(cc2 cc2Var, dd3 dd3Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = cc2Var;
        this.b = dd3Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        cc2 cc2Var = this.e;
        dd3 dd3Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof yc2) {
                    ((yc2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (cc2Var.B.remove(dd3Var.a)) {
                    cc2Var.d(dd3Var.a);
                    cc2Var.G();
                    return;
                }
                return;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleX(1.0f);
                if (view instanceof yc2) {
                    ((yc2) view).setAnimationOffsetX(0.0f);
                } else {
                    view.setTranslationX(0.0f);
                }
                view.setTranslationY(0.0f);
                if (cc2Var.B.remove(dd3Var.b)) {
                    cc2Var.d(dd3Var.b);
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
                zc9 zc9Var = this.b.a;
                return;
            default:
                zc9 zc9Var2 = this.b.b;
                return;
        }
    }
}
