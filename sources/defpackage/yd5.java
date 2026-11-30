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
public final class yd5 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public yd5(gv5 gv5Var, RectF rectF) {
        this.a = (byte) 5;
        this.b = gv5Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 13:
                ((hh6) this.b).s = null;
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
                ((zd5) obj).H = null;
                return;
            case 1:
                jh5 jh5Var = (jh5) obj;
                jh5Var.A0 = 1.0f;
                jh5Var.invalidate();
                return;
            case 2:
                ar5 ar5Var = (ar5) obj;
                ar5Var.a.getPainting().c(null, ar5Var.a.getCurrentColor(), true, null);
                ar5Var.r = null;
                return;
            case 3:
                r rVar = (r) obj;
                if (animator == rVar.c0) {
                    rVar.m();
                    rVar.setVisibility(4);
                    return;
                }
                return;
            case 4:
                gt5 gt5Var = (gt5) obj;
                gt5Var.a = null;
                gt5Var.b = false;
                return;
            case 5:
                gv5 gv5Var = (gv5) obj;
                cv5 cv5Var = gv5Var.C;
                if (cv5Var != null) {
                    cv5Var.setProgress(1.0f);
                    gv5Var.C.invalidate();
                }
                gv5Var.y(1.0f);
                gv5Var.x0 = null;
                return;
            case 6:
                wa2 wa2Var = (wa2) obj;
                ((cx5) wa2Var.e).A1 = false;
                TextView[] textViewArr = (TextView[]) wa2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 7:
                ox5 ox5Var = (ox5) obj;
                if (!ox5Var.f) {
                    ox5Var.c.setVisibility(8);
                    return;
                }
                return;
            case 8:
                super.onAnimationEnd(animator);
                wz5 wz5Var = (wz5) obj;
                ImageView imageView = wz5Var.c;
                wz5Var.c = wz5Var.d;
                wz5Var.d = imageView;
                imageView.bringToFront();
                wz5Var.d.setVisibility(8);
                wz5Var.h = null;
                return;
            case 9:
                ((s36) obj).h.setVisibility(8);
                return;
            case 10:
                we4 we4Var = (we4) obj;
                FrameLayout frameLayout = we4Var.b;
                b81 b81Var = (b81) we4Var.c;
                if (b81Var.getParent() != null) {
                    frameLayout.removeView(b81Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((fb) we4Var.d);
                return;
            case 11:
                la6 la6Var = (la6) obj;
                qa6 qa6Var = la6Var.L;
                if (qa6Var != null && la6Var.J == qa6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    la6Var.K = ofFloat;
                    ofFloat.addUpdateListener(new zh4(this, (byte) 23));
                    la6Var.K.setStartDelay(3000L);
                    la6Var.K.setDuration(550L);
                    la6Var.K.setInterpolator(new LinearInterpolator());
                    la6Var.K.start();
                    return;
                }
                return;
            case 12:
                yd6 yd6Var = (yd6) obj;
                yd6Var.E = false;
                yd6Var.x0();
                return;
            case 13:
                hh6 hh6Var = (hh6) obj;
                if (hh6Var.s != null && hh6Var.n != null) {
                    hh6Var.r.setVisibility(4);
                    hh6Var.s = null;
                    return;
                }
                return;
            case 14:
                bic bicVar = ((MediaController) obj).j0;
                if (bicVar != null) {
                    bicVar.f0();
                    return;
                }
                return;
            case 15:
                try {
                    ((bic) obj).l0();
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 16:
                t67 t67Var = (t67) obj;
                t67Var.d0.h = null;
                t67Var.e(t67Var.T, t67Var.S);
                return;
            case 17:
                ((g87) obj).U.setVisibility(8);
                return;
            case 18:
                mq7 mq7Var = (mq7) obj;
                mq7Var.f = 1.0f;
                mq7Var.invalidate();
                return;
            case 19:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (animator.equals(notificationsCustomSettingsActivity.e)) {
                    notificationsCustomSettingsActivity.e = null;
                    return;
                }
                return;
            case 20:
                NumberTextView numberTextView = (NumberTextView) obj;
                numberTextView.d = null;
                numberTextView.b.clear();
                return;
            case 21:
                mx7 mx7Var = (mx7) obj;
                if (animator == mx7Var.r) {
                    mx7Var.f = mx7Var.h;
                    mx7Var.h = -1;
                    mx7Var.r = null;
                    return;
                }
                return;
            case 22:
                super.onAnimationEnd(animator);
                yy7 yy7Var = (yy7) obj;
                ImageView imageView2 = yy7Var.c;
                yy7Var.c = yy7Var.d;
                yy7Var.d = imageView2;
                imageView2.bringToFront();
                yy7Var.d.setVisibility(8);
                yy7Var.h = null;
                return;
            case 23:
                e18 e18Var = (e18) obj;
                e18Var.T = null;
                e18Var.r.setText("");
                z08 z08Var = e18Var.s;
                int i = z08.n;
                z08Var.b(false);
                e18Var.setVisibility(8);
                e18Var.b0 = 0.0f;
                e18Var.h(0.0f);
                e18Var.setAlpha(0.0f);
                e18Var.j();
                return;
            case 24:
                AnimatorSet animatorSet = (AnimatorSet) obj;
                if (animatorSet != null) {
                    animatorSet.start();
                    return;
                }
                return;
            case 25:
                z08 z08Var2 = (z08) ((gf0) obj).c;
                AnimatorSet animatorSet2 = (AnimatorSet) z08Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    z08Var2.e = null;
                    return;
                }
                return;
            case 26:
                g68 g68Var = (g68) obj;
                ih1 ih1Var = g68Var.Y;
                if (ih1Var != null) {
                    if (ih1Var.getParent() != null) {
                        ((ViewGroup) g68Var.Y.getParent()).removeView(g68Var.Y);
                    }
                    g68Var.Y = null;
                }
                g68Var.a0 = null;
                super.onAnimationEnd(animator);
                return;
            case 27:
                f78 f78Var = (f78) obj;
                m88 m88Var = f78Var.c8;
                m88Var.invalidate();
                f78Var.setAnimatedTop(0);
                m88Var.F2 = true;
                View view = f78Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    f78Var.v2.setTranslationY(((1.0f - f78Var.getTopViewEnterProgress()) * f78Var.v2.getLayoutParams().height) + f78Var.I2);
                }
                m88Var.O1 = null;
                return;
            case 28:
                TextView[] textViewArr2 = ((j88) obj).c;
                textViewArr2[1].setVisibility(8);
                textViewArr2[0].setAlpha(1.0f);
                textViewArr2[0].setTranslationY(0.0f);
                return;
            default:
                ba8 ba8Var = (ba8) obj;
                if (animator.equals(ba8Var.n)) {
                    ba8Var.n = null;
                    return;
                }
                return;
        }
    }

    public yd5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
