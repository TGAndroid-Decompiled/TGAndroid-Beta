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
public final class yp4 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public yp4(View view) {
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
                zp4 zp4Var = (zp4) obj;
                AnimatorSet animatorSet = zp4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    zp4Var.o1 = null;
                    return;
                }
                return;
            case 5:
                ((jp5) obj).h = null;
                return;
            case 7:
                a66 a66Var = (a66) obj;
                AnimatorSet animatorSet2 = a66Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    a66Var.Q1 = null;
                    return;
                }
                return;
            case 19:
                yo8 yo8Var = (yo8) obj;
                AnimatorSet animatorSet3 = yo8Var.Q;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    yo8Var.Q = null;
                    return;
                }
                return;
            case 20:
                gq8 gq8Var = (gq8) obj;
                if (animator.equals(gq8Var.o0)) {
                    gq8Var.o0 = null;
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
        hl1 hl1Var;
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
                zp4 zp4Var = (zp4) obj;
                AnimatorSet animatorSet = zp4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z3) {
                        zp4Var.p1.setVisibility(4);
                    }
                    zp4Var.o1 = null;
                    return;
                }
                return;
            case 1:
                jw4 jw4Var = (jw4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                jw4Var.n = f7;
                jw4Var.invalidate();
                return;
            case 2:
                if (!z3) {
                    ((i35) obj).M.setVisibility(8);
                    return;
                }
                return;
            case 3:
                yl5 yl5Var = (yl5) obj;
                yl5Var.I4 = null;
                p5b subtitleTextView = yl5Var.G1.getSubtitleTextView();
                if (!z3) {
                    f8 = cn.M(20.0f);
                }
                subtitleTextView.setTranslationY(f8);
                return;
            case 4:
                fn5 fn5Var = (fn5) obj;
                dn5 dn5Var = fn5Var.a;
                if (!fn5Var.K) {
                    if (z3) {
                        f8 = 1.0f;
                    }
                    fn5Var.g0 = f8;
                    fn5Var.Z.setPinnedProgress(f8);
                    dn5Var.setScaleX(1.0f - (fn5Var.g0 * 0.6f));
                    dn5Var.setScaleY(1.0f - (fn5Var.g0 * 0.6f));
                    if (fn5Var.b0) {
                        fn5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                jp5 jp5Var = (jp5) obj;
                if (jp5Var.h != null && (hl1Var = jp5Var.f) != null) {
                    if (z3) {
                        hl1Var.setVisibility(4);
                    } else {
                        jp5Var.n.setVisibility(4);
                    }
                    jp5Var.h = null;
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
                a66 a66Var = (a66) obj;
                AnimatorSet animatorSet2 = a66Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        a66Var.R1.setVisibility(4);
                    }
                    a66Var.Q1 = null;
                    return;
                }
                return;
            case 8:
                k66 k66Var = (k66) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                k66Var.a2 = f7;
                k66Var.b.invalidate();
                if (!z3) {
                    k66Var.O1.setVisibility(8);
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
                    cn.r(runnable);
                    limitPreviewView.o0.run();
                    return;
                }
                return;
            case 10:
                yl8 yl8Var = (yl8) obj;
                ew ewVar = yl8Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                ewVar.setAlpha(f7);
                View view2 = yl8Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                yl8Var.invalidate();
                return;
            case 11:
                ev6 ev6Var = (ev6) obj;
                if (!z3) {
                    ev6Var.Z.setVisibility(4);
                }
                AnimatorSet animatorSet3 = ev6Var.P;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ev6Var.P = null;
                    return;
                }
                return;
            case 12:
                gj7 gj7Var = (gj7) obj;
                if (gj7Var.getParent() != null) {
                    ((ViewGroup) gj7Var.getParent()).removeView(gj7Var);
                }
                hv1 hv1Var = (hv1) gj7Var;
                ji7 ji7Var = hv1Var.L.B5;
                if (ji7Var != null) {
                    ji7Var.x = null;
                }
                if (z3) {
                    cn.h3(new gv1(hv1Var, (byte) 0), 15L);
                    return;
                }
                return;
            case 13:
                aj7 aj7Var = (aj7) obj;
                aj7Var.T = null;
                aj7Var.g(z3, false);
                return;
            case 14:
                sq7 sq7Var = (sq7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                sq7Var.e = f;
                sq7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    sq7Var.c[i4].setTranslationX(cn.Y1(sq7Var.e, 0, -cn.M(62.0f)));
                    TextView textView = sq7Var.c[i4];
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
                    TextView textView2 = sq7Var.c[i4];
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
                    textView2.setAlpha(cn.V1(f2, f3, sq7Var.e));
                    sq7Var.d[i4].setTranslationX(cn.Y1(sq7Var.e, 0, -cn.M(62.0f)));
                    TextView textView3 = sq7Var.d[i4];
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
                    TextView textView4 = sq7Var.d[i4];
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
                    textView4.setAlpha(cn.V1(f4, f5, sq7Var.e));
                }
                return;
            case 15:
                if (!z3) {
                    ((lx7) obj).b.setVisibility(8);
                    return;
                }
                return;
            case 16:
                xd8 xd8Var = (xd8) obj;
                if (!z3) {
                    xd8Var.F1.setVisibility(8);
                    xd8Var.F1.k();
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
                ag8 ag8Var = (ag8) obj;
                TextView textView5 = ag8Var.x;
                b6 b6Var = ag8Var.e;
                if (z3) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                b6Var.setScaleX(cn.V1(0.8f, 1.0f, f6));
                b6Var.setScaleY(cn.V1(0.8f, 1.0f, f6));
                b6Var.setAlpha(cn.V1(0.0f, 1.0f, f6));
                textView5.setScaleX(cn.V1(1.0f, 0.9f, f6));
                textView5.setScaleY(cn.V1(1.0f, 0.9f, f6));
                textView5.setAlpha(cn.V1(1.0f, 0.0f, f6));
                ag8Var.s.setAlpha(cn.V1(0.0f, 1.0f, f6));
                return;
            case 19:
                yo8 yo8Var = (yo8) obj;
                AnimatorSet animatorSet4 = yo8Var.Q;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    yo8Var.Q = null;
                    if (!z3) {
                        yo8Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                gq8 gq8Var = (gq8) obj;
                if (animator.equals(gq8Var.o0)) {
                    if (!z3) {
                        gq8Var.d0.setVisibility(4);
                        gq8Var.e0.setVisibility(4);
                    }
                    gq8Var.o0 = null;
                    return;
                }
                return;
            case 21:
                nv8 nv8Var = (nv8) obj;
                ((br2) nv8Var).H.q1.e();
                if (z3) {
                    nv8Var.x.accept(Integer.valueOf(nv8Var.s));
                }
                if (nv8Var.getParent() != null) {
                    ((ViewGroup) nv8Var.getParent()).removeView(nv8Var);
                    return;
                }
                return;
            case 22:
                kz8 kz8Var = (kz8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                kz8Var.I = f7;
                return;
            case 23:
                q19 q19Var = (q19) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                q19Var.U = f7;
                q19Var.n.invalidate();
                o19 o19Var = q19Var.r;
                if (o19Var != null) {
                    o19Var.invalidate();
                    return;
                }
                return;
            case 24:
                i99 i99Var = (i99) obj;
                ProfileActivity profileActivity = i99Var.n;
                if (i99Var.h) {
                    c5b c5bVar = profileActivity.X0;
                    if (c5bVar != null) {
                        c5bVar.setClickable(false);
                    }
                } else {
                    i99Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.o7;
                profileActivity.F4(false);
                return;
            case 25:
                ze9 ze9Var = (ze9) obj;
                if (z3) {
                    ze9Var.c.setVisibility(8);
                    return;
                } else {
                    ze9Var.f.setVisibility(8);
                    return;
                }
            case 26:
                if (!z3) {
                    ((zu9) obj).w.setVisibility(8);
                    return;
                }
                return;
            case 27:
                uea ueaVar = (uea) obj;
                if (animator == ueaVar.K) {
                    if (!z3) {
                        f7 = 0.0f;
                    }
                    ueaVar.J = f7;
                    ueaVar.setShown(f7);
                    if (!z3) {
                        ueaVar.setVisibility(8);
                    }
                    ueaVar.b(true);
                    return;
                }
                return;
            case 28:
                pga pgaVar = (pga) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                pgaVar.w = f7;
                if (pgaVar.W) {
                    pgaVar.R.invalidate();
                    return;
                }
                return;
            default:
                tja tjaVar = (tja) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = tjaVar.w;
                if (z3) {
                    f8 = 1.0f;
                }
                tjaVar.P = f8;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f8);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(m93.g.getInterpolation(tjaVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i5 = 0; i5 < itemsCount; i5++) {
                    float s = cn.s(tjaVar.P, i5, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i5).setTranslationY((1.0f - s) * cn.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i5).setAlpha(s);
                }
                tjaVar.R = null;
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
                    ((ev6) obj).Z.setVisibility(0);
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
                i99 i99Var = (i99) obj;
                ProfileActivity profileActivity = i99Var.n;
                c5b c5bVar = profileActivity.X0;
                if (c5bVar != null && !z) {
                    c5bVar.setClickable(true);
                }
                profileActivity.u4(true);
                i99Var.setVisibility(0);
                profileActivity.F4(false);
                return;
            case 25:
                ze9 ze9Var = (ze9) obj;
                ImageView imageView = ze9Var.c;
                fl2 fl2Var = ze9Var.f;
                if (z) {
                    fl2Var.setAlpha(0.0f);
                    fl2Var.setVisibility(0);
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

    public yp4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public yp4(View view, boolean z) {
        this.a = (byte) 6;
        this.c = view;
        this.b = z;
    }
}
