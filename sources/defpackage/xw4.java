package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.r;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class xw4 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public xw4(sy5 sy5Var, RectF rectF) {
        this.a = (byte) 11;
        this.b = sy5Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 19:
                ((uk6) this.b).s = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hx4 hx4Var = (hx4) ((fn0) obj).c;
                hx4Var.G.setVisibility(8);
                hx4Var.d.setVisibility(8);
                return;
            case 1:
                ((c05) obj).b.r1.setVisibility(8);
                return;
            case 2:
                td5 td5Var = ((wc5) obj).p;
                td5 td5Var2 = td5.o5;
                td5Var.M0();
                td5Var.b.invalidate();
                td5Var.F1.invalidate();
                if (td5Var.h2) {
                    td5Var.h2 = false;
                    td5Var.y0(true);
                    return;
                }
                return;
            case 3:
                super.onAnimationEnd(animator);
                jd5 jd5Var = (jd5) obj;
                jd5Var.G = null;
                td5 td5Var3 = jd5Var.L;
                td5Var3.F1.invalidate();
                td5Var3.P3.invalidate();
                td5Var3.b.invalidate();
                td5Var3.A1();
                jd5Var.H.clear();
                jd5Var.I.clear();
                return;
            case 4:
                te5 te5Var = ((pe5) obj).t0;
                if (te5Var.x0.getParent() != null) {
                    te5Var.a.removeView(te5Var.x0);
                    return;
                }
                return;
            case 5:
                if5 if5Var = (if5) obj;
                if5Var.s = null;
                if5Var.r = 1.0f;
                if5Var.a();
                if5Var.d();
                return;
            case 6:
                ((jh5) obj).H = null;
                return;
            case 7:
                uk5 uk5Var = (uk5) obj;
                uk5Var.A0 = 1.0f;
                uk5Var.invalidate();
                return;
            case 8:
                ku5 ku5Var = (ku5) obj;
                ku5Var.a.getPainting().c(null, ku5Var.a.getCurrentColor(), true, null);
                ku5Var.r = null;
                return;
            case 9:
                r rVar = (r) obj;
                if (animator == rVar.c0) {
                    rVar.m();
                    rVar.setVisibility(4);
                    return;
                }
                return;
            case 10:
                qw5 qw5Var = (qw5) obj;
                qw5Var.a = null;
                qw5Var.b = false;
                return;
            case 11:
                sy5 sy5Var = (sy5) obj;
                oy5 oy5Var = sy5Var.E;
                if (oy5Var != null) {
                    oy5Var.setProgress(1.0f);
                    sy5Var.E.invalidate();
                }
                sy5Var.y(1.0f);
                sy5Var.F0 = null;
                return;
            case 12:
                jc2 jc2Var = (jc2) obj;
                ((n06) jc2Var.e).w1 = false;
                TextView[] textViewArr = (TextView[]) jc2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 13:
                z06 z06Var = (z06) obj;
                if (!z06Var.f) {
                    z06Var.c.setVisibility(8);
                    return;
                }
                return;
            case 14:
                super.onAnimationEnd(animator);
                g36 g36Var = (g36) obj;
                ImageView imageView = g36Var.c;
                g36Var.c = g36Var.d;
                g36Var.d = imageView;
                imageView.bringToFront();
                g36Var.d.setVisibility(8);
                g36Var.h = null;
                return;
            case 15:
                ((c76) obj).h.setVisibility(8);
                return;
            case 16:
                hh4 hh4Var = (hh4) obj;
                FrameLayout frameLayout = hh4Var.b;
                e91 e91Var = (e91) hh4Var.c;
                if (e91Var.getParent() != null) {
                    frameLayout.removeView(e91Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((ib) hh4Var.d);
                return;
            case 17:
                yd6 yd6Var = (yd6) obj;
                de6 de6Var = yd6Var.L;
                if (de6Var != null && yd6Var.J == de6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    yd6Var.K = ofFloat;
                    ofFloat.addUpdateListener(new ud6(this, (byte) 0));
                    yd6Var.K.setStartDelay(3000L);
                    yd6Var.K.setDuration(550L);
                    yd6Var.K.setInterpolator(new LinearInterpolator());
                    yd6Var.K.start();
                    return;
                }
                return;
            case 18:
                lh6 lh6Var = (lh6) obj;
                lh6Var.E = false;
                lh6Var.y0();
                return;
            case 19:
                uk6 uk6Var = (uk6) obj;
                if (uk6Var.s != null && uk6Var.n != null) {
                    uk6Var.r.setVisibility(4);
                    uk6Var.s = null;
                    return;
                }
                return;
            case 20:
                inc incVar = ((MediaController) obj).j0;
                if (incVar != null) {
                    incVar.f0();
                    return;
                }
                return;
            case 21:
                try {
                    ((inc) obj).l0();
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 22:
                ga7 ga7Var = (ga7) obj;
                ga7Var.d0.h = null;
                ga7Var.e(ga7Var.T, ga7Var.S);
                return;
            case 23:
                ((tb7) obj).U.setVisibility(8);
                return;
            case 24:
                gv7 gv7Var = (gv7) obj;
                gv7Var.f = 1.0f;
                gv7Var.invalidate();
                return;
            case 25:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (animator.equals(notificationsCustomSettingsActivity.e)) {
                    notificationsCustomSettingsActivity.e = null;
                    return;
                }
                return;
            case 26:
                NumberTextView numberTextView = (NumberTextView) obj;
                numberTextView.d = null;
                numberTextView.b.clear();
                return;
            case 27:
                c28 c28Var = (c28) obj;
                if (animator == c28Var.r) {
                    c28Var.f = c28Var.h;
                    c28Var.h = -1;
                    c28Var.r = null;
                    return;
                }
                return;
            case 28:
                super.onAnimationEnd(animator);
                o38 o38Var = (o38) obj;
                ImageView imageView2 = o38Var.c;
                o38Var.c = o38Var.d;
                o38Var.d = imageView2;
                imageView2.bringToFront();
                o38Var.d.setVisibility(8);
                o38Var.h = null;
                return;
            default:
                v58 v58Var = (v58) obj;
                v58Var.T = null;
                v58Var.r.setText("");
                q58 q58Var = v58Var.s;
                int i = q58.n;
                q58Var.b(false);
                v58Var.setVisibility(8);
                v58Var.b0 = 0.0f;
                v58Var.h(0.0f);
                v58Var.setAlpha(0.0f);
                v58Var.j();
                return;
        }
    }

    public xw4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
