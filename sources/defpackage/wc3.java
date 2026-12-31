package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class wc3 extends AnimatorListenerAdapter {
    public final byte a;
    public final rc9 b;
    public final int c;
    public final View d;
    public final int e;
    public final ViewPropertyAnimator f;
    public final ipa h;

    public wc3(ipa ipaVar, rc9 rc9Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator, byte b) {
        this.a = b;
        this.h = ipaVar;
        this.b = rc9Var;
        this.c = i;
        this.d = view;
        this.e = i2;
        this.f = viewPropertyAnimator;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        int i = this.e;
        int i2 = this.c;
        View view = this.d;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    view.setTranslationX(0.0f);
                }
                if (i != 0) {
                    view.setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    view.setTranslationX(0.0f);
                }
                if (i != 0) {
                    view.setTranslationY(0.0f);
                }
                View view2 = this.b.a;
                if (view2 instanceof hh3) {
                    ((hh3) view2).setMoving(false);
                    return;
                } else if (view2 instanceof tl3) {
                    ((tl3) view2).a = false;
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rc9 rc9Var = this.b;
        ipa ipaVar = this.h;
        ViewPropertyAnimator viewPropertyAnimator = this.f;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                ad3 ad3Var = (ad3) ipaVar;
                ad3Var.P(rc9Var);
                ad3Var.v(rc9Var);
                ad3Var.z.remove(rc9Var);
                ad3Var.G();
                ad3Var.z(rc9Var);
                return;
            default:
                viewPropertyAnimator.setListener(null);
                kj3 kj3Var = (kj3) ipaVar;
                kj3Var.v(rc9Var);
                kj3Var.w.remove(rc9Var);
                kj3Var.A();
                View view = rc9Var.a;
                if (view instanceof hh3) {
                    ((hh3) view).setMoving(false);
                } else if (view instanceof tl3) {
                    ((tl3) view).a = false;
                }
                View view2 = this.d;
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
