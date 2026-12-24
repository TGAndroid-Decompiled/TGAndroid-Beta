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
public final class xx4 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public xx4(g16 g16Var, RectF rectF) {
        this.a = (byte) 14;
        this.b = g16Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 22:
                ((nn6) this.b).s = null;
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
                hy4 hy4Var = (hy4) ((jn0) obj).c;
                hy4Var.G.setVisibility(8);
                hy4Var.d.setVisibility(8);
                return;
            case 1:
                a15 a15Var = (a15) obj;
                if (a15Var.w == animator) {
                    a15Var.w = null;
                    return;
                }
                return;
            case 2:
                s15 s15Var = (s15) obj;
                if (s15Var.F == animator) {
                    s15Var.F = null;
                    if (!s15Var.E) {
                        s15Var.w.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((h25) obj).b.r1.setVisibility(8);
                return;
            case 4:
                pc5 pc5Var = (pc5) obj;
                if (pc5Var.k == animator) {
                    pc5Var.k = null;
                    if (pc5Var.e == 2) {
                        pc5Var.e();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                jg5 jg5Var = ((mf5) obj).p;
                jg5 jg5Var2 = jg5.o5;
                jg5Var.N0();
                jg5Var.b.invalidate();
                jg5Var.F1.invalidate();
                if (jg5Var.h2) {
                    jg5Var.h2 = false;
                    jg5Var.z0(true);
                    return;
                }
                return;
            case 6:
                super.onAnimationEnd(animator);
                zf5 zf5Var = (zf5) obj;
                zf5Var.G = null;
                jg5 jg5Var3 = zf5Var.L;
                jg5Var3.F1.invalidate();
                jg5Var3.P3.invalidate();
                jg5Var3.b.invalidate();
                jg5Var3.B1();
                zf5Var.H.clear();
                zf5Var.I.clear();
                return;
            case 7:
                jh5 jh5Var = ((fh5) obj).t0;
                if (jh5Var.x0.getParent() != null) {
                    jh5Var.a.removeView(jh5Var.x0);
                    return;
                }
                return;
            case 8:
                xh5 xh5Var = (xh5) obj;
                xh5Var.s = null;
                xh5Var.r = 1.0f;
                xh5Var.a();
                xh5Var.d();
                return;
            case 9:
                ((xj5) obj).H = null;
                return;
            case 10:
                in5 in5Var = (in5) obj;
                in5Var.A0 = 1.0f;
                in5Var.invalidate();
                return;
            case 11:
                xw5 xw5Var = (xw5) obj;
                xw5Var.a.getPainting().c(null, xw5Var.a.getCurrentColor(), true, null);
                xw5Var.r = null;
                return;
            case 12:
                r rVar = (r) obj;
                if (animator == rVar.c0) {
                    rVar.m();
                    rVar.setVisibility(4);
                    return;
                }
                return;
            case 13:
                fz5 fz5Var = (fz5) obj;
                fz5Var.a = null;
                fz5Var.b = false;
                return;
            case 14:
                g16 g16Var = (g16) obj;
                c16 c16Var = g16Var.E;
                if (c16Var != null) {
                    c16Var.setProgress(1.0f);
                    g16Var.E.invalidate();
                }
                g16Var.y(1.0f);
                g16Var.F0 = null;
                return;
            case 15:
                qc2 qc2Var = (qc2) obj;
                ((b36) qc2Var.e).w1 = false;
                TextView[] textViewArr = (TextView[]) qc2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 16:
                n36 n36Var = (n36) obj;
                if (!n36Var.f) {
                    n36Var.c.setVisibility(8);
                    return;
                }
                return;
            case 17:
                super.onAnimationEnd(animator);
                w56 w56Var = (w56) obj;
                ImageView imageView = w56Var.c;
                w56Var.c = w56Var.d;
                w56Var.d = imageView;
                imageView.bringToFront();
                w56Var.d.setVisibility(8);
                w56Var.h = null;
                return;
            case 18:
                ((u96) obj).h.setVisibility(8);
                return;
            case 19:
                xh4 xh4Var = (xh4) obj;
                FrameLayout frameLayout = xh4Var.b;
                k91 k91Var = (k91) xh4Var.c;
                if (k91Var.getParent() != null) {
                    frameLayout.removeView(k91Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) xh4Var.d);
                return;
            case 20:
                pg6 pg6Var = (pg6) obj;
                ug6 ug6Var = pg6Var.L;
                if (ug6Var != null && pg6Var.J == ug6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    pg6Var.K = ofFloat;
                    ofFloat.addUpdateListener(new hg6(this, (byte) 2));
                    pg6Var.K.setStartDelay(3000L);
                    pg6Var.K.setDuration(550L);
                    pg6Var.K.setInterpolator(new LinearInterpolator());
                    pg6Var.K.start();
                    return;
                }
                return;
            case 21:
                ck6 ck6Var = (ck6) obj;
                ck6Var.E = false;
                ck6Var.z0();
                return;
            case 22:
                nn6 nn6Var = (nn6) obj;
                if (nn6Var.s != null && nn6Var.n != null) {
                    nn6Var.r.setVisibility(4);
                    nn6Var.s = null;
                    return;
                }
                return;
            case 23:
                ctc ctcVar = ((MediaController) obj).j0;
                if (ctcVar != null) {
                    ctcVar.f0();
                    return;
                }
                return;
            case 24:
                try {
                    ((ctc) obj).l0();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 25:
                bd7 bd7Var = (bd7) obj;
                bd7Var.d0.h = null;
                bd7Var.e(bd7Var.T, bd7Var.S);
                return;
            case 26:
                ((pe7) obj).U.setVisibility(8);
                return;
            case 27:
                fy7 fy7Var = (fy7) obj;
                fy7Var.f = 1.0f;
                fy7Var.invalidate();
                return;
            case 28:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (animator.equals(notificationsCustomSettingsActivity.e)) {
                    notificationsCustomSettingsActivity.e = null;
                    return;
                }
                return;
            default:
                NumberTextView numberTextView = (NumberTextView) obj;
                numberTextView.d = null;
                numberTextView.b.clear();
                return;
        }
    }

    public xx4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
