package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProfileActivity;
public final class xk4 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public xk4(View view) {
        this.a = (byte) 6;
        this.c = view;
        this.b = true;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                yk4 yk4Var = (yk4) obj;
                AnimatorSet animatorSet = yk4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    yk4Var.l1 = null;
                    return;
                }
                return;
            case 5:
                ((uj5) obj).h = null;
                return;
            case 7:
                a06 a06Var = (a06) obj;
                AnimatorSet animatorSet2 = a06Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    a06Var.N1 = null;
                    return;
                }
                return;
            case 19:
                li8 li8Var = (li8) obj;
                AnimatorSet animatorSet3 = li8Var.N;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    li8Var.N = null;
                    return;
                }
                return;
            case 20:
                rj8 rj8Var = (rj8) obj;
                if (animator.equals(rj8Var.l0)) {
                    rj8Var.l0 = null;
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
        lj1 lj1Var;
        float f;
        boolean z;
        int i;
        float f2;
        float f3;
        boolean z2;
        int i2;
        float f4;
        float f5;
        float f6;
        byte b = this.a;
        int i3 = 4;
        float f7 = 1.0f;
        float f8 = 0.0f;
        boolean z3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                yk4 yk4Var = (yk4) obj;
                AnimatorSet animatorSet = yk4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z3) {
                        yk4Var.m1.setVisibility(4);
                    }
                    yk4Var.l1 = null;
                    return;
                }
                return;
            case 1:
                ir4 ir4Var = (ir4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                ir4Var.n = f7;
                ir4Var.invalidate();
                return;
            case 2:
                if (!z3) {
                    ((hy4) obj).J.setVisibility(8);
                    return;
                }
                return;
            case 3:
                jg5 jg5Var = (jg5) obj;
                jg5Var.F4 = null;
                xxa subtitleTextView = jg5Var.D1.getSubtitleTextView();
                if (!z3) {
                    f8 = bm.M(20.0f);
                }
                subtitleTextView.setTranslationY(f8);
                return;
            case 4:
                qh5 qh5Var = (qh5) obj;
                oh5 oh5Var = qh5Var.a;
                if (!qh5Var.H) {
                    if (z3) {
                        f8 = 1.0f;
                    }
                    qh5Var.d0 = f8;
                    qh5Var.W.setPinnedProgress(f8);
                    oh5Var.setScaleX(1.0f - (qh5Var.d0 * 0.6f));
                    oh5Var.setScaleY(1.0f - (qh5Var.d0 * 0.6f));
                    if (qh5Var.Y) {
                        qh5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                uj5 uj5Var = (uj5) obj;
                if (uj5Var.h != null && (lj1Var = uj5Var.f) != null) {
                    if (z3) {
                        lj1Var.setVisibility(4);
                    } else {
                        uj5Var.n.setVisibility(4);
                    }
                    uj5Var.h = null;
                    return;
                }
                return;
            case 6:
                super.onAnimationEnd(animator);
                View view = (View) obj;
                if (z3) {
                    i3 = 8;
                }
                view.setVisibility(i3);
                return;
            case 7:
                a06 a06Var = (a06) obj;
                AnimatorSet animatorSet2 = a06Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        a06Var.O1.setVisibility(4);
                    }
                    a06Var.N1 = null;
                    return;
                }
                return;
            case 8:
                k06 k06Var = (k06) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                k06Var.X1 = f7;
                k06Var.b.invalidate();
                if (!z3) {
                    k06Var.L1.setVisibility(8);
                    return;
                }
                return;
            case 9:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                if (z3) {
                    limitPreviewView.k0 = false;
                }
                Runnable runnable = limitPreviewView.l0;
                if (runnable != null) {
                    bm.r(runnable);
                    limitPreviewView.l0.run();
                    return;
                }
                return;
            case 10:
                kf8 kf8Var = (kf8) obj;
                cv cvVar = kf8Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                cvVar.setAlpha(f7);
                View view2 = kf8Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                kf8Var.invalidate();
                return;
            case 11:
                cp6 cp6Var = (cp6) obj;
                if (!z3) {
                    cp6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = cp6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    cp6Var.M = null;
                    return;
                }
                return;
            case 12:
                hd7 hd7Var = (hd7) obj;
                if (hd7Var.getParent() != null) {
                    ((ViewGroup) hd7Var.getParent()).removeView(hd7Var);
                }
                kt1 kt1Var = (kt1) hd7Var;
                jc7 jc7Var = kt1Var.I.y5;
                if (jc7Var != null) {
                    jc7Var.x = null;
                }
                if (z3) {
                    bm.h3(new jt1(kt1Var, (byte) 0), 15L);
                    return;
                }
                return;
            case 13:
                bd7 bd7Var = (bd7) obj;
                bd7Var.Q = null;
                bd7Var.g(z3, false);
                return;
            case 14:
                sk7 sk7Var = (sk7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                sk7Var.e = f;
                sk7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    sk7Var.c[i4].setTranslationX(bm.Y1(sk7Var.e, 0, -bm.M(62.0f)));
                    TextView textView = sk7Var.c[i4];
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z == z3) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    textView.setVisibility(i);
                    TextView textView2 = sk7Var.c[i4];
                    if (i4 == 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    if (i4 == 1) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    textView2.setAlpha(bm.V1(f2, f3, sk7Var.e));
                    sk7Var.d[i4].setTranslationX(bm.Y1(sk7Var.e, 0, -bm.M(62.0f)));
                    TextView textView3 = sk7Var.d[i4];
                    if (i4 == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2 == z3) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    textView3.setVisibility(i2);
                    TextView textView4 = sk7Var.d[i4];
                    if (i4 == 0) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.0f;
                    }
                    if (i4 == 1) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    textView4.setAlpha(bm.V1(f4, f5, sk7Var.e));
                }
                return;
            case 15:
                if (!z3) {
                    ((dr7) obj).b.setVisibility(8);
                    return;
                }
                return;
            case 16:
                l78 l78Var = (l78) obj;
                if (!z3) {
                    l78Var.C1.setVisibility(8);
                    l78Var.C1.k();
                    return;
                }
                return;
            case 17:
                if (!z3) {
                    ((PasscodeActivity) obj).w.setVisibility(8);
                    return;
                }
                return;
            case 18:
                n98 n98Var = (n98) obj;
                TextView textView5 = n98Var.x;
                b6 b6Var = n98Var.e;
                if (z3) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                b6Var.setScaleX(bm.V1(0.8f, 1.0f, f6));
                b6Var.setScaleY(bm.V1(0.8f, 1.0f, f6));
                b6Var.setAlpha(bm.V1(0.0f, 1.0f, f6));
                textView5.setScaleX(bm.V1(1.0f, 0.9f, f6));
                textView5.setScaleY(bm.V1(1.0f, 0.9f, f6));
                textView5.setAlpha(bm.V1(1.0f, 0.0f, f6));
                n98Var.s.setAlpha(bm.V1(0.0f, 1.0f, f6));
                return;
            case 19:
                li8 li8Var = (li8) obj;
                AnimatorSet animatorSet4 = li8Var.N;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    li8Var.N = null;
                    if (!z3) {
                        li8Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                rj8 rj8Var = (rj8) obj;
                if (animator.equals(rj8Var.l0)) {
                    if (!z3) {
                        rj8Var.a0.setVisibility(4);
                        rj8Var.b0.setVisibility(4);
                    }
                    rj8Var.l0 = null;
                    return;
                }
                return;
            case 21:
                bp8 bp8Var = (bp8) obj;
                ((so2) bp8Var).E.n1.e();
                if (z3) {
                    bp8Var.x.accept(Integer.valueOf(bp8Var.s));
                }
                if (bp8Var.getParent() != null) {
                    ((ViewGroup) bp8Var.getParent()).removeView(bp8Var);
                    return;
                }
                return;
            case 22:
                ws8 ws8Var = (ws8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                ws8Var.F = f7;
                return;
            case 23:
                cv8 cv8Var = (cv8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                cv8Var.R = f7;
                cv8Var.n.invalidate();
                av8 av8Var = cv8Var.r;
                if (av8Var != null) {
                    av8Var.invalidate();
                    return;
                }
                return;
            case 24:
                q29 q29Var = (q29) obj;
                ProfileActivity profileActivity = q29Var.n;
                if (q29Var.h) {
                    kxa kxaVar = profileActivity.U0;
                    if (kxaVar != null) {
                        kxaVar.setClickable(false);
                    }
                } else {
                    q29Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.g7;
                profileActivity.v4(false);
                return;
            case 25:
                j89 j89Var = (j89) obj;
                if (z3) {
                    j89Var.c.setVisibility(8);
                    return;
                } else {
                    j89Var.f.setVisibility(8);
                    return;
                }
            case 26:
                if (!z3) {
                    ((ho9) obj).w.setVisibility(8);
                    return;
                }
                return;
            case 27:
                k7a k7aVar = (k7a) obj;
                if (animator == k7aVar.H) {
                    if (!z3) {
                        f7 = 0.0f;
                    }
                    k7aVar.G = f7;
                    k7aVar.setShown(f7);
                    if (!z3) {
                        k7aVar.setVisibility(8);
                    }
                    k7aVar.b(true);
                    return;
                }
                return;
            case 28:
                e9a e9aVar = (e9a) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                e9aVar.w = f7;
                if (e9aVar.T) {
                    e9aVar.O.invalidate();
                    return;
                }
                return;
            default:
                fca fcaVar = (fca) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = fcaVar.w;
                if (z3) {
                    f8 = 1.0f;
                }
                fcaVar.M = f8;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f8);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(a73.g.getInterpolation(fcaVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i5 = 0; i5 < itemsCount; i5++) {
                    float s = bm.s(fcaVar.M, i5, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i5).setTranslationY((1.0f - s) * bm.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i5).setAlpha(s);
                }
                fcaVar.O = null;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        boolean z = this.b;
        switch (b) {
            case 11:
                if (z) {
                    ((cp6) obj).W.setVisibility(0);
                    return;
                }
                return;
            case 17:
                if (z) {
                    ((PasscodeActivity) obj).w.setVisibility(0);
                    return;
                }
                return;
            case 24:
                q29 q29Var = (q29) obj;
                ProfileActivity profileActivity = q29Var.n;
                kxa kxaVar = profileActivity.U0;
                if (kxaVar != null && !z) {
                    kxaVar.setClickable(true);
                }
                profileActivity.k4(true);
                q29Var.setVisibility(0);
                profileActivity.v4(false);
                return;
            case 25:
                j89 j89Var = (j89) obj;
                ImageView imageView = j89Var.c;
                yi2 yi2Var = j89Var.f;
                if (z) {
                    yi2Var.setAlpha(0.0f);
                    yi2Var.setVisibility(0);
                    return;
                }
                imageView.setAlpha(0.0f);
                imageView.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public xk4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public xk4(View view, boolean z) {
        this.a = (byte) 6;
        this.c = view;
        this.b = z;
    }
}
