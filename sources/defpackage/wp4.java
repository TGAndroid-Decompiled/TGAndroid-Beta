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
public final class wp4 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public wp4(View view) {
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
                xp4 xp4Var = (xp4) obj;
                AnimatorSet animatorSet = xp4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    xp4Var.o1 = null;
                    return;
                }
                return;
            case 5:
                ((fp5) obj).h = null;
                return;
            case 7:
                x56 x56Var = (x56) obj;
                AnimatorSet animatorSet2 = x56Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    x56Var.Q1 = null;
                    return;
                }
                return;
            case 19:
                yn8 yn8Var = (yn8) obj;
                AnimatorSet animatorSet3 = yn8Var.Q;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    yn8Var.Q = null;
                    return;
                }
                return;
            case 20:
                gp8 gp8Var = (gp8) obj;
                if (animator.equals(gp8Var.o0)) {
                    gp8Var.o0 = null;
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
        fl1 fl1Var;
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
                xp4 xp4Var = (xp4) obj;
                AnimatorSet animatorSet = xp4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z3) {
                        xp4Var.p1.setVisibility(4);
                    }
                    xp4Var.o1 = null;
                    return;
                }
                return;
            case 1:
                hw4 hw4Var = (hw4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                hw4Var.n = f7;
                hw4Var.invalidate();
                return;
            case 2:
                if (!z3) {
                    ((g35) obj).M.setVisibility(8);
                    return;
                }
                return;
            case 3:
                ul5 ul5Var = (ul5) obj;
                ul5Var.I4 = null;
                q4b subtitleTextView = ul5Var.G1.getSubtitleTextView();
                if (!z3) {
                    f8 = cn.M(20.0f);
                }
                subtitleTextView.setTranslationY(f8);
                return;
            case 4:
                bn5 bn5Var = (bn5) obj;
                zm5 zm5Var = bn5Var.a;
                if (!bn5Var.K) {
                    if (z3) {
                        f8 = 1.0f;
                    }
                    bn5Var.g0 = f8;
                    bn5Var.Z.setPinnedProgress(f8);
                    zm5Var.setScaleX(1.0f - (bn5Var.g0 * 0.6f));
                    zm5Var.setScaleY(1.0f - (bn5Var.g0 * 0.6f));
                    if (bn5Var.b0) {
                        bn5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                fp5 fp5Var = (fp5) obj;
                if (fp5Var.h != null && (fl1Var = fp5Var.f) != null) {
                    if (z3) {
                        fl1Var.setVisibility(4);
                    } else {
                        fp5Var.n.setVisibility(4);
                    }
                    fp5Var.h = null;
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
                x56 x56Var = (x56) obj;
                AnimatorSet animatorSet2 = x56Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        x56Var.R1.setVisibility(4);
                    }
                    x56Var.Q1 = null;
                    return;
                }
                return;
            case 8:
                h66 h66Var = (h66) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                h66Var.a2 = f7;
                h66Var.b.invalidate();
                if (!z3) {
                    h66Var.O1.setVisibility(8);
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
                yk8 yk8Var = (yk8) obj;
                ew ewVar = yk8Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                ewVar.setAlpha(f7);
                View view2 = yk8Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                yk8Var.invalidate();
                return;
            case 11:
                bv6 bv6Var = (bv6) obj;
                if (!z3) {
                    bv6Var.Z.setVisibility(4);
                }
                AnimatorSet animatorSet3 = bv6Var.P;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    bv6Var.P = null;
                    return;
                }
                return;
            case 12:
                si7 si7Var = (si7) obj;
                if (si7Var.getParent() != null) {
                    ((ViewGroup) si7Var.getParent()).removeView(si7Var);
                }
                fv1 fv1Var = (fv1) si7Var;
                uh7 uh7Var = fv1Var.L.B5;
                if (uh7Var != null) {
                    uh7Var.x = null;
                }
                if (z3) {
                    cn.h3(new ev1(fv1Var, (byte) 0), 15L);
                    return;
                }
                return;
            case 13:
                mi7 mi7Var = (mi7) obj;
                mi7Var.T = null;
                mi7Var.g(z3, false);
                return;
            case 14:
                fq7 fq7Var = (fq7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                fq7Var.e = f;
                fq7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    fq7Var.c[i4].setTranslationX(cn.Y1(fq7Var.e, 0, -cn.M(62.0f)));
                    TextView textView = fq7Var.c[i4];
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
                    TextView textView2 = fq7Var.c[i4];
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
                    textView2.setAlpha(cn.V1(f2, f3, fq7Var.e));
                    fq7Var.d[i4].setTranslationX(cn.Y1(fq7Var.e, 0, -cn.M(62.0f)));
                    TextView textView3 = fq7Var.d[i4];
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
                    TextView textView4 = fq7Var.d[i4];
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
                    textView4.setAlpha(cn.V1(f4, f5, fq7Var.e));
                }
                return;
            case 15:
                if (!z3) {
                    ((xw7) obj).b.setVisibility(8);
                    return;
                }
                return;
            case 16:
                xc8 xc8Var = (xc8) obj;
                if (!z3) {
                    xc8Var.F1.setVisibility(8);
                    xc8Var.F1.k();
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
                af8 af8Var = (af8) obj;
                TextView textView5 = af8Var.x;
                b6 b6Var = af8Var.e;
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
                af8Var.s.setAlpha(cn.V1(0.0f, 1.0f, f6));
                return;
            case 19:
                yn8 yn8Var = (yn8) obj;
                AnimatorSet animatorSet4 = yn8Var.Q;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    yn8Var.Q = null;
                    if (!z3) {
                        yn8Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                gp8 gp8Var = (gp8) obj;
                if (animator.equals(gp8Var.o0)) {
                    if (!z3) {
                        gp8Var.d0.setVisibility(4);
                        gp8Var.e0.setVisibility(4);
                    }
                    gp8Var.o0 = null;
                    return;
                }
                return;
            case 21:
                nu8 nu8Var = (nu8) obj;
                ((zq2) nu8Var).H.q1.e();
                if (z3) {
                    nu8Var.x.accept(Integer.valueOf(nu8Var.s));
                }
                if (nu8Var.getParent() != null) {
                    ((ViewGroup) nu8Var.getParent()).removeView(nu8Var);
                    return;
                }
                return;
            case 22:
                ky8 ky8Var = (ky8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                ky8Var.I = f7;
                return;
            case 23:
                r09 r09Var = (r09) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                r09Var.U = f7;
                r09Var.n.invalidate();
                p09 p09Var = r09Var.r;
                if (p09Var != null) {
                    p09Var.invalidate();
                    return;
                }
                return;
            case 24:
                j89 j89Var = (j89) obj;
                ProfileActivity profileActivity = j89Var.n;
                if (j89Var.h) {
                    c4b c4bVar = profileActivity.X0;
                    if (c4bVar != null) {
                        c4bVar.setClickable(false);
                    }
                } else {
                    j89Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.o7;
                profileActivity.F4(false);
                return;
            case 25:
                ae9 ae9Var = (ae9) obj;
                if (z3) {
                    ae9Var.c.setVisibility(8);
                    return;
                } else {
                    ae9Var.f.setVisibility(8);
                    return;
                }
            case 26:
                if (!z3) {
                    ((zt9) obj).w.setVisibility(8);
                    return;
                }
                return;
            case 27:
                uda udaVar = (uda) obj;
                if (animator == udaVar.K) {
                    if (!z3) {
                        f7 = 0.0f;
                    }
                    udaVar.J = f7;
                    udaVar.setShown(f7);
                    if (!z3) {
                        udaVar.setVisibility(8);
                    }
                    udaVar.b(true);
                    return;
                }
                return;
            case 28:
                qfa qfaVar = (qfa) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                qfaVar.w = f7;
                if (qfaVar.W) {
                    qfaVar.R.invalidate();
                    return;
                }
                return;
            default:
                tia tiaVar = (tia) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = tiaVar.w;
                if (z3) {
                    f8 = 1.0f;
                }
                tiaVar.P = f8;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f8);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(k93.g.getInterpolation(tiaVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i5 = 0; i5 < itemsCount; i5++) {
                    float s = cn.s(tiaVar.P, i5, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i5).setTranslationY((1.0f - s) * cn.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i5).setAlpha(s);
                }
                tiaVar.R = null;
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
                    ((bv6) obj).Z.setVisibility(0);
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
                j89 j89Var = (j89) obj;
                ProfileActivity profileActivity = j89Var.n;
                c4b c4bVar = profileActivity.X0;
                if (c4bVar != null && !z) {
                    c4bVar.setClickable(true);
                }
                profileActivity.u4(true);
                j89Var.setVisibility(0);
                profileActivity.F4(false);
                return;
            case 25:
                ae9 ae9Var = (ae9) obj;
                ImageView imageView = ae9Var.c;
                dl2 dl2Var = ae9Var.f;
                if (z) {
                    dl2Var.setAlpha(0.0f);
                    dl2Var.setVisibility(0);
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

    public wp4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public wp4(View view, boolean z) {
        this.a = (byte) 6;
        this.c = view;
        this.b = z;
    }
}
