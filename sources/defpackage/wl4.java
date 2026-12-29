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
public final class wl4 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public wl4(View view) {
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
                xl4 xl4Var = (xl4) obj;
                AnimatorSet animatorSet = xl4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    xl4Var.o1 = null;
                    return;
                }
                return;
            case 5:
                ((pj5) obj).h = null;
                return;
            case 7:
                c06 c06Var = (c06) obj;
                AnimatorSet animatorSet2 = c06Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    c06Var.Q1 = null;
                    return;
                }
                return;
            case 19:
                ei8 ei8Var = (ei8) obj;
                AnimatorSet animatorSet3 = ei8Var.Q;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ei8Var.Q = null;
                    return;
                }
                return;
            case 20:
                kj8 kj8Var = (kj8) obj;
                if (animator.equals(kj8Var.o0)) {
                    kj8Var.o0 = null;
                    return;
                }
                return;
            case 29:
                ((ula) obj).n = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        rj1 rj1Var;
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
        qi5 qi5Var;
        byte b = this.a;
        int i3 = 4;
        float f7 = 1.0f;
        float f8 = 0.0f;
        boolean z3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                xl4 xl4Var = (xl4) obj;
                AnimatorSet animatorSet = xl4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z3) {
                        xl4Var.p1.setVisibility(4);
                    }
                    xl4Var.o1 = null;
                    return;
                }
                return;
            case 1:
                fs4 fs4Var = (fs4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                fs4Var.n = f7;
                fs4Var.invalidate();
                return;
            case 2:
                if (!z3) {
                    ((dz4) obj).M.setVisibility(8);
                    return;
                }
                return;
            case 3:
                og5 og5Var = (og5) obj;
                og5Var.I4 = null;
                bwa subtitleTextView = og5Var.G1.getSubtitleTextView();
                if (!z3) {
                    f8 = nm.M(20.0f);
                }
                subtitleTextView.setTranslationY(f8);
                return;
            case 4:
                th5 th5Var = (th5) obj;
                rh5 rh5Var = th5Var.a;
                if (!th5Var.K) {
                    if (z3) {
                        f8 = 1.0f;
                    }
                    th5Var.g0 = f8;
                    th5Var.Z.setPinnedProgress(f8);
                    rh5Var.setScaleX(1.0f - (th5Var.g0 * 0.6f));
                    rh5Var.setScaleY(1.0f - (th5Var.g0 * 0.6f));
                    if (th5Var.b0) {
                        th5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                pj5 pj5Var = (pj5) obj;
                if (pj5Var.h != null && (rj1Var = pj5Var.f) != null) {
                    if (z3) {
                        rj1Var.setVisibility(4);
                    } else {
                        pj5Var.n.setVisibility(4);
                    }
                    pj5Var.h = null;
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
                c06 c06Var = (c06) obj;
                AnimatorSet animatorSet2 = c06Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        c06Var.R1.setVisibility(4);
                    }
                    c06Var.Q1 = null;
                    return;
                }
                return;
            case 8:
                l06 l06Var = (l06) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                l06Var.a2 = f7;
                l06Var.b.invalidate();
                if (!z3) {
                    l06Var.O1.setVisibility(8);
                    return;
                }
                return;
            case 9:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                if (z3) {
                    limitPreviewView.n0 = false;
                }
                Runnable runnable = limitPreviewView.o0;
                if (runnable != null) {
                    nm.r(runnable);
                    limitPreviewView.o0.run();
                    return;
                }
                return;
            case 10:
                if8 if8Var = (if8) obj;
                ov ovVar = if8Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                ovVar.setAlpha(f7);
                View view2 = if8Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                if8Var.invalidate();
                return;
            case 11:
                kp6 kp6Var = (kp6) obj;
                if (!z3) {
                    kp6Var.Z.setVisibility(4);
                }
                AnimatorSet animatorSet3 = kp6Var.P;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    kp6Var.P = null;
                    return;
                }
                return;
            case 12:
                cd7 cd7Var = (cd7) obj;
                if (cd7Var.getParent() != null) {
                    ((ViewGroup) cd7Var.getParent()).removeView(cd7Var);
                }
                ot1 ot1Var = (ot1) cd7Var;
                hc7 hc7Var = ot1Var.L.C5;
                if (hc7Var != null) {
                    hc7Var.x = null;
                }
                if (z3) {
                    nm.i3(new nt1(ot1Var, (byte) 0), 15L);
                    return;
                }
                return;
            case 13:
                wc7 wc7Var = (wc7) obj;
                wc7Var.T = null;
                wc7Var.g(z3, false);
                return;
            case 14:
                pk7 pk7Var = (pk7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                pk7Var.e = f;
                pk7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    pk7Var.c[i4].setTranslationX(nm.Y1(pk7Var.e, 0, -nm.M(62.0f)));
                    TextView textView = pk7Var.c[i4];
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
                    TextView textView2 = pk7Var.c[i4];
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
                    textView2.setAlpha(nm.V1(f2, f3, pk7Var.e));
                    pk7Var.d[i4].setTranslationX(nm.Y1(pk7Var.e, 0, -nm.M(62.0f)));
                    TextView textView3 = pk7Var.d[i4];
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
                    TextView textView4 = pk7Var.d[i4];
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
                    textView4.setAlpha(nm.V1(f4, f5, pk7Var.e));
                }
                return;
            case 15:
                if (!z3) {
                    ((ir7) obj).b.setVisibility(8);
                    return;
                }
                return;
            case 16:
                q78 q78Var = (q78) obj;
                if (!z3) {
                    q78Var.F1.setVisibility(8);
                    q78Var.F1.k();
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
                r98 r98Var = (r98) obj;
                TextView textView5 = r98Var.x;
                a6 a6Var = r98Var.e;
                if (z3) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                a6Var.setScaleX(nm.V1(0.8f, 1.0f, f6));
                a6Var.setScaleY(nm.V1(0.8f, 1.0f, f6));
                a6Var.setAlpha(nm.V1(0.0f, 1.0f, f6));
                textView5.setScaleX(nm.V1(1.0f, 0.9f, f6));
                textView5.setScaleY(nm.V1(1.0f, 0.9f, f6));
                textView5.setAlpha(nm.V1(1.0f, 0.0f, f6));
                r98Var.s.setAlpha(nm.V1(0.0f, 1.0f, f6));
                return;
            case 19:
                ei8 ei8Var = (ei8) obj;
                AnimatorSet animatorSet4 = ei8Var.Q;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    ei8Var.Q = null;
                    if (!z3) {
                        ei8Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                kj8 kj8Var = (kj8) obj;
                if (animator.equals(kj8Var.o0)) {
                    if (!z3) {
                        kj8Var.d0.setVisibility(4);
                        kj8Var.e0.setVisibility(4);
                    }
                    kj8Var.o0 = null;
                    return;
                }
                return;
            case 21:
                ro8 ro8Var = (ro8) obj;
                ((fo2) ro8Var).H.q1.e();
                if (z3) {
                    ro8Var.x.accept(Integer.valueOf(ro8Var.s));
                }
                if (ro8Var.getParent() != null) {
                    ((ViewGroup) ro8Var.getParent()).removeView(ro8Var);
                    return;
                }
                return;
            case 22:
                ns8 ns8Var = (ns8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                ns8Var.I = f7;
                return;
            case 23:
                uu8 uu8Var = (uu8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                uu8Var.U = f7;
                uu8Var.n.invalidate();
                su8 su8Var = uu8Var.r;
                if (su8Var != null) {
                    su8Var.invalidate();
                    return;
                }
                return;
            case 24:
                b29 b29Var = (b29) obj;
                ProfileActivity profileActivity = b29Var.n;
                if (b29Var.h) {
                    nva nvaVar = profileActivity.X0;
                    if (nvaVar != null) {
                        nvaVar.setClickable(false);
                    }
                } else {
                    b29Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.o7;
                profileActivity.F4(false);
                return;
            case 25:
                p79 p79Var = (p79) obj;
                if (z3) {
                    p79Var.c.setVisibility(8);
                    return;
                } else {
                    p79Var.f.setVisibility(8);
                    return;
                }
            case 26:
                m6a m6aVar = (m6a) obj;
                if (animator == m6aVar.K) {
                    if (!z3) {
                        f7 = 0.0f;
                    }
                    m6aVar.J = f7;
                    m6aVar.setShown(f7);
                    if (!z3) {
                        m6aVar.setVisibility(8);
                    }
                    m6aVar.b(true);
                    return;
                }
                return;
            case 27:
                i8a i8aVar = (i8a) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                i8aVar.w = f7;
                if (i8aVar.W) {
                    i8aVar.R.invalidate();
                    return;
                }
                return;
            case 28:
                mba mbaVar = (mba) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = mbaVar.w;
                if (z3) {
                    f8 = 1.0f;
                }
                mbaVar.P = f8;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f8);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(i63.g.getInterpolation(mbaVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i5 = 0; i5 < itemsCount; i5++) {
                    float s = nm.s(mbaVar.P, i5, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i5).setTranslationY((1.0f - s) * nm.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i5).setAlpha(s);
                }
                mbaVar.R = null;
                return;
            default:
                ula ulaVar = (ula) obj;
                if (ulaVar.n != null && (qi5Var = ulaVar.r) != null) {
                    if (!z3) {
                        qi5Var.setVisibility(4);
                    }
                    ulaVar.n = null;
                    return;
                }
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
                    ((kp6) obj).Z.setVisibility(0);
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
                b29 b29Var = (b29) obj;
                ProfileActivity profileActivity = b29Var.n;
                nva nvaVar = profileActivity.X0;
                if (nvaVar != null && !z) {
                    nvaVar.setClickable(true);
                }
                profileActivity.u4(true);
                b29Var.setVisibility(0);
                profileActivity.F4(false);
                return;
            case 25:
                p79 p79Var = (p79) obj;
                ImageView imageView = p79Var.c;
                ki2 ki2Var = p79Var.f;
                if (z) {
                    ki2Var.setAlpha(0.0f);
                    ki2Var.setVisibility(0);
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

    public wl4(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public wl4(View view, boolean z) {
        this.a = (byte) 6;
        this.c = view;
        this.b = z;
    }
}
