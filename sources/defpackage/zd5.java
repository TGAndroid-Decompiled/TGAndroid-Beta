package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.r;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class zd5 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public zd5(by5 by5Var, RectF rectF) {
        this.a = (byte) 7;
        this.b = by5Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 15:
                ((dk6) this.b).s = null;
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
                ee5 ee5Var = ((ae5) obj).t0;
                if (ee5Var.x0.getParent() != null) {
                    ee5Var.a.removeView(ee5Var.x0);
                    return;
                }
                return;
            case 1:
                te5 te5Var = (te5) obj;
                te5Var.s = null;
                te5Var.r = 1.0f;
                te5Var.a();
                te5Var.d();
                return;
            case 2:
                ((ug5) obj).H = null;
                return;
            case 3:
                ek5 ek5Var = (ek5) obj;
                ek5Var.A0 = 1.0f;
                ek5Var.invalidate();
                return;
            case 4:
                ut5 ut5Var = (ut5) obj;
                ut5Var.a.getPainting().c(null, ut5Var.a.getCurrentColor(), true, null);
                ut5Var.r = null;
                return;
            case 5:
                r rVar = (r) obj;
                if (animator == rVar.c0) {
                    rVar.m();
                    rVar.setVisibility(4);
                    return;
                }
                return;
            case 6:
                bw5 bw5Var = (bw5) obj;
                bw5Var.a = null;
                bw5Var.b = false;
                return;
            case 7:
                by5 by5Var = (by5) obj;
                xx5 xx5Var = by5Var.C;
                if (xx5Var != null) {
                    xx5Var.setProgress(1.0f);
                    by5Var.C.invalidate();
                }
                by5Var.y(1.0f);
                by5Var.x0 = null;
                return;
            case 8:
                ec2 ec2Var = (ec2) obj;
                ((xz5) ec2Var.e).w1 = false;
                TextView[] textViewArr = (TextView[]) ec2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 9:
                j06 j06Var = (j06) obj;
                if (!j06Var.f) {
                    j06Var.c.setVisibility(8);
                    return;
                }
                return;
            case 10:
                super.onAnimationEnd(animator);
                q26 q26Var = (q26) obj;
                ImageView imageView = q26Var.c;
                q26Var.c = q26Var.d;
                q26Var.d = imageView;
                imageView.bringToFront();
                q26Var.d.setVisibility(8);
                q26Var.h = null;
                return;
            case 11:
                ((m66) obj).h.setVisibility(8);
                return;
            case 12:
                sg4 sg4Var = (sg4) obj;
                FrameLayout frameLayout = sg4Var.b;
                y81 y81Var = (y81) sg4Var.c;
                if (y81Var.getParent() != null) {
                    frameLayout.removeView(y81Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((gb) sg4Var.d);
                return;
            case 13:
                hd6 hd6Var = (hd6) obj;
                md6 md6Var = hd6Var.L;
                if (md6Var != null && hd6Var.J == md6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    hd6Var.K = ofFloat;
                    ofFloat.addUpdateListener(new xh4(this, (byte) 26));
                    hd6Var.K.setStartDelay(3000L);
                    hd6Var.K.setDuration(550L);
                    hd6Var.K.setInterpolator(new LinearInterpolator());
                    hd6Var.K.start();
                    return;
                }
                return;
            case 14:
                ug6 ug6Var = (ug6) obj;
                ug6Var.E = false;
                ug6Var.y0();
                return;
            case 15:
                dk6 dk6Var = (dk6) obj;
                if (dk6Var.s != null && dk6Var.n != null) {
                    dk6Var.r.setVisibility(4);
                    dk6Var.s = null;
                    return;
                }
                return;
            case 16:
                llc llcVar = ((MediaController) obj).j0;
                if (llcVar != null) {
                    llcVar.f0();
                    return;
                }
                return;
            case 17:
                try {
                    ((llc) obj).l0();
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 18:
                o97 o97Var = (o97) obj;
                o97Var.d0.h = null;
                o97Var.e(o97Var.T, o97Var.S);
                return;
            case 19:
                ((bb7) obj).U.setVisibility(8);
                return;
            case 20:
                mt7 mt7Var = (mt7) obj;
                mt7Var.f = 1.0f;
                mt7Var.invalidate();
                return;
            case 21:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (animator.equals(notificationsCustomSettingsActivity.e)) {
                    notificationsCustomSettingsActivity.e = null;
                    return;
                }
                return;
            case 22:
                NumberTextView numberTextView = (NumberTextView) obj;
                numberTextView.d = null;
                numberTextView.b.clear();
                return;
            case 23:
                n08 n08Var = (n08) obj;
                if (animator == n08Var.r) {
                    n08Var.f = n08Var.h;
                    n08Var.h = -1;
                    n08Var.r = null;
                    return;
                }
                return;
            case 24:
                super.onAnimationEnd(animator);
                z18 z18Var = (z18) obj;
                ImageView imageView2 = z18Var.c;
                z18Var.c = z18Var.d;
                z18Var.d = imageView2;
                imageView2.bringToFront();
                z18Var.d.setVisibility(8);
                z18Var.h = null;
                return;
            case 25:
                d48 d48Var = (d48) obj;
                d48Var.T = null;
                d48Var.r.setText("");
                y38 y38Var = d48Var.s;
                int i = y38.n;
                y38Var.b(false);
                d48Var.setVisibility(8);
                d48Var.b0 = 0.0f;
                d48Var.h(0.0f);
                d48Var.setAlpha(0.0f);
                d48Var.j();
                return;
            case 26:
                AnimatorSet animatorSet = (AnimatorSet) obj;
                if (animatorSet != null) {
                    animatorSet.start();
                    return;
                }
                return;
            case 27:
                y38 y38Var2 = (y38) ((dg0) obj).c;
                AnimatorSet animatorSet2 = (AnimatorSet) y38Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    y38Var2.e = null;
                    return;
                }
                return;
            case 28:
                g98 g98Var = (g98) obj;
                hi1 hi1Var = g98Var.Y;
                if (hi1Var != null) {
                    if (hi1Var.getParent() != null) {
                        ((ViewGroup) g98Var.Y.getParent()).removeView(g98Var.Y);
                    }
                    g98Var.Y = null;
                }
                g98Var.a0 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                fa8 fa8Var = (fa8) obj;
                nb8 nb8Var = fa8Var.d8;
                nb8Var.invalidate();
                fa8Var.setAnimatedTop(0);
                nb8Var.P2 = true;
                View view = fa8Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    fa8Var.v2.setTranslationY(((1.0f - fa8Var.getTopViewEnterProgress()) * fa8Var.v2.getLayoutParams().height) + fa8Var.I2);
                }
                nb8Var.Y1 = null;
                return;
        }
    }

    public zd5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
