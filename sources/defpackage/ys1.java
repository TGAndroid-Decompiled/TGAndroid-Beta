package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class ys1 extends AnimatorListenerAdapter {
    public final byte a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ys1(ye2 ye2Var, pp9 pp9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = ye2Var;
        this.c = pp9Var;
        this.b = i;
        this.d = view;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                if (this.b != 0) {
                    ((View) this.d).setTranslationY(0.0f);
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
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                rx1 rx1Var = (rx1) obj;
                rx1Var.l6 = true;
                ((e) rx1Var).fragmentBeginToShow = true;
                rx1Var.Ea = null;
                an.i3(new tq1(this, (byte) 5), 32L);
                super.onAnimationEnd(animator);
                rx1Var.q1.invalidate();
                rx1Var.q1.setSkipBackgroundDrawing(false);
                rx1Var.Ba = false;
                rx1 rx1Var2 = (rx1) obj2;
                rx1Var2.Da = 0.0f;
                rx1Var2.fragmentView.invalidate();
                rx1Var2.E0.invalidate();
                rx1Var2.Ca = null;
                rx1Var.fragmentView.setAlpha(1.0f);
                ((Runnable) obj3).run();
                rx1Var.t1.setTranslationY(0.0f);
                rx1Var2.t1.setTranslationY(0.0f);
                rx1Var2.t1.getAvatarImageView().setTranslationY(0.0f);
                rx1Var.t1.getAvatarImageView().setScaleX(1.0f);
                rx1Var.t1.getAvatarImageView().setScaleY(1.0f);
                rx1Var.t1.getAvatarImageView().setAlpha(1.0f);
                rx1Var2.t1.getAvatarImageView().setScaleX(1.0f);
                rx1Var2.t1.getAvatarImageView().setScaleY(1.0f);
                rx1Var2.t1.getAvatarImageView().setAlpha(1.0f);
                v22 v22Var = rx1Var2.f1;
                if (v22Var != null) {
                    v22Var.setAlpha(1.0f);
                    return;
                }
                return;
            case 1:
                animator.removeAllListeners();
                ye2 ye2Var = (ye2) obj3;
                pp9 pp9Var = (pp9) obj2;
                ye2Var.X(pp9Var.a);
                View view = pp9Var.a;
                if (view instanceof wf2) {
                    wf2 wf2Var = (wf2) view;
                    if (wf2Var.Nb) {
                        wf2Var.Nb = false;
                        wf2Var.setVisibility(0);
                    }
                    qh7 currentMessagesGroup = wf2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        ph7 ph7Var = currentMessagesGroup.m;
                        ph7Var.n = 1.0f;
                        ph7Var.h = 0.0f;
                        ph7Var.f = 0.0f;
                        ph7Var.g = 0.0f;
                        ph7Var.e = 0.0f;
                        ph7Var.j = false;
                    }
                }
                if (ye2Var.z.remove(pp9Var)) {
                    ye2Var.v(pp9Var);
                    ye2Var.G();
                    return;
                }
                return;
            case 2:
                t65 t65Var = (t65) obj3;
                t65Var.g0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                t65Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                t65Var.h.scrollTo(0, this.b);
                t65Var.H.set(t65Var.i0);
                t65Var.requestLayout();
                t65Var.invalidate();
                return;
            case 3:
                rb6 rb6Var = (rb6) obj3;
                rb6Var.K0 = rb6Var.L0;
                rb6Var.L0 = -1;
                rb6Var.J0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == rb6Var.N0) {
                    rb6Var.N0 = null;
                    return;
                }
                return;
            default:
                sd8 sd8Var = (sd8) obj3;
                sd8Var.C0 = sd8Var.D0;
                sd8Var.D0 = -1;
                sd8Var.A0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == sd8Var.F0) {
                    sd8Var.F0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        int i;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                super.onAnimationStart(animator);
                i = ((e) ((rx1) obj3)).currentAccount;
                this.b = e38.f(i).p(null, this.b, true);
                return;
            case 1:
                return;
            case 2:
            default:
                super.onAnimationStart(animator);
                return;
            case 3:
                rb6 rb6Var = (rb6) obj2;
                vd8 vd8Var = rb6Var.P0;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b == 2) {
                    rb6Var.setTextWeightRange(rb6Var.w0);
                    return;
                }
                p31 currentBrush = rb6Var.A0.getCurrentBrush();
                if (!(currentBrush instanceof j31) && !(currentBrush instanceof l31)) {
                    vd8Var.b(0.05f, 1.0f);
                    return;
                } else {
                    vd8Var.b(0.4f, 1.75f);
                    return;
                }
            case 4:
                sd8 sd8Var = (sd8) obj2;
                vd8 vd8Var2 = sd8Var.H0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b == 2) {
                    sd8Var.setTextWeightRange(sd8Var.n0);
                    return;
                }
                p31 currentBrush2 = sd8Var.s0.getCurrentBrush();
                if (!(currentBrush2 instanceof j31) && !(currentBrush2 instanceof l31)) {
                    vd8Var2.b(0.05f, 1.0f);
                    return;
                } else {
                    vd8Var2.b(0.4f, 1.75f);
                    return;
                }
        }
    }

    public ys1(FrameLayout frameLayout, ViewGroup viewGroup, ViewGroup viewGroup2, int i, byte b) {
        this.a = b;
        this.e = frameLayout;
        this.c = viewGroup;
        this.d = viewGroup2;
        this.b = i;
    }

    public ys1(rx1 rx1Var, rx1 rx1Var2, Runnable runnable) {
        this.a = (byte) 0;
        this.d = rx1Var;
        this.c = rx1Var2;
        this.e = runnable;
    }

    private final void a(Animator animator) {
    }
}
