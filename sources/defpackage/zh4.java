package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProfileActivity;
public final class zh4 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public zh4(View view) {
        this.a = (byte) 7;
        this.c = view;
        this.b = true;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 1:
                vj4 vj4Var = (vj4) obj;
                AnimatorSet animatorSet = vj4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    vj4Var.l1 = null;
                    return;
                }
                return;
            case 6:
                ((rg5) obj).h = null;
                return;
            case 8:
                ww5 ww5Var = (ww5) obj;
                AnimatorSet animatorSet2 = ww5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ww5Var.N1 = null;
                    return;
                }
                return;
            case 20:
                cd8 cd8Var = (cd8) obj;
                AnimatorSet animatorSet3 = cd8Var.L;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    cd8Var.L = null;
                    return;
                }
                return;
            case 21:
                je8 je8Var = (je8) obj;
                if (animator.equals(je8Var.l0)) {
                    je8Var.l0 = null;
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
        ej1 ej1Var;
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
                ai4 ai4Var = (ai4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                ai4Var.s = f7;
                ai4Var.invalidate();
                return;
            case 1:
                vj4 vj4Var = (vj4) obj;
                AnimatorSet animatorSet = vj4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z3) {
                        vj4Var.m1.setVisibility(4);
                    }
                    vj4Var.l1 = null;
                    return;
                }
                return;
            case 2:
                dq4 dq4Var = (dq4) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                dq4Var.n = f7;
                dq4Var.invalidate();
                return;
            case 3:
                if (!z3) {
                    ((rw4) obj).J.setVisibility(8);
                    return;
                }
                return;
            case 4:
                dd5 dd5Var = (dd5) obj;
                dd5Var.F4 = null;
                tra subtitleTextView = dd5Var.D1.getSubtitleTextView();
                if (!z3) {
                    f8 = ol.M(20.0f);
                }
                subtitleTextView.setTranslationY(f8);
                return;
            case 5:
                le5 le5Var = (le5) obj;
                je5 je5Var = le5Var.a;
                if (!le5Var.H) {
                    if (z3) {
                        f8 = 1.0f;
                    }
                    le5Var.d0 = f8;
                    le5Var.W.setPinnedProgress(f8);
                    je5Var.setScaleX(1.0f - (le5Var.d0 * 0.6f));
                    je5Var.setScaleY(1.0f - (le5Var.d0 * 0.6f));
                    if (le5Var.Y) {
                        le5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                rg5 rg5Var = (rg5) obj;
                if (rg5Var.h != null && (ej1Var = rg5Var.f) != null) {
                    if (z3) {
                        ej1Var.setVisibility(4);
                    } else {
                        rg5Var.n.setVisibility(4);
                    }
                    rg5Var.h = null;
                    return;
                }
                return;
            case 7:
                super.onAnimationEnd(animator);
                View view = (View) obj;
                if (z3) {
                    i3 = 8;
                }
                view.setVisibility(i3);
                return;
            case 8:
                ww5 ww5Var = (ww5) obj;
                AnimatorSet animatorSet2 = ww5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z3) {
                        ww5Var.O1.setVisibility(4);
                    }
                    ww5Var.N1 = null;
                    return;
                }
                return;
            case 9:
                gx5 gx5Var = (gx5) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                gx5Var.X1 = f7;
                gx5Var.b.invalidate();
                if (!z3) {
                    gx5Var.L1.setVisibility(8);
                    return;
                }
                return;
            case 10:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                if (z3) {
                    limitPreviewView.k0 = false;
                }
                Runnable runnable = limitPreviewView.l0;
                if (runnable != null) {
                    ol.r(runnable);
                    limitPreviewView.l0.run();
                    return;
                }
                return;
            case 11:
                aa8 aa8Var = (aa8) obj;
                ru ruVar = aa8Var.c;
                if (z3) {
                    f7 = 0.0f;
                }
                ruVar.setAlpha(f7);
                View view2 = aa8Var.a;
                if (!z3) {
                    f8 = 0.5f;
                }
                view2.setAlpha(f8);
                aa8Var.invalidate();
                return;
            case 12:
                rl6 rl6Var = (rl6) obj;
                if (!z3) {
                    rl6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = rl6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    rl6Var.M = null;
                    return;
                }
                return;
            case 13:
                u97 u97Var = (u97) obj;
                if (u97Var.getParent() != null) {
                    ((ViewGroup) u97Var.getParent()).removeView(u97Var);
                }
                lt1 lt1Var = (lt1) u97Var;
                w87 w87Var = lt1Var.I.x5;
                if (w87Var != null) {
                    w87Var.x = null;
                }
                if (z3) {
                    ol.e3(new kt1(lt1Var, (byte) 1), 15L);
                    return;
                }
                return;
            case 14:
                o97 o97Var = (o97) obj;
                o97Var.Q = null;
                o97Var.g(z3, false);
                return;
            case 15:
                bh7 bh7Var = (bh7) obj;
                if (z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                bh7Var.e = f;
                bh7Var.invalidate();
                for (int i4 = 0; i4 < 2; i4++) {
                    bh7Var.c[i4].setTranslationX(ol.V1(bh7Var.e, 0, -ol.M(62.0f)));
                    TextView textView = bh7Var.c[i4];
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
                    TextView textView2 = bh7Var.c[i4];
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
                    textView2.setAlpha(ol.S1(f2, f3, bh7Var.e));
                    bh7Var.d[i4].setTranslationX(ol.V1(bh7Var.e, 0, -ol.M(62.0f)));
                    TextView textView3 = bh7Var.d[i4];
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
                    TextView textView4 = bh7Var.d[i4];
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
                    textView4.setAlpha(ol.S1(f4, f5, bh7Var.e));
                }
                return;
            case 16:
                if (!z3) {
                    ((nn7) obj).b.setVisibility(8);
                    return;
                }
                return;
            case 17:
                b28 b28Var = (b28) obj;
                if (!z3) {
                    b28Var.T1.setVisibility(8);
                    b28Var.T1.k();
                    return;
                }
                return;
            case 18:
                if (!z3) {
                    ((PasscodeActivity) obj).w.setVisibility(8);
                    return;
                }
                return;
            case 19:
                d48 d48Var = (d48) obj;
                TextView textView5 = d48Var.x;
                b6 b6Var = d48Var.e;
                if (z3) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                b6Var.setScaleX(ol.S1(0.8f, 1.0f, f6));
                b6Var.setScaleY(ol.S1(0.8f, 1.0f, f6));
                b6Var.setAlpha(ol.S1(0.0f, 1.0f, f6));
                textView5.setScaleX(ol.S1(1.0f, 0.9f, f6));
                textView5.setScaleY(ol.S1(1.0f, 0.9f, f6));
                textView5.setAlpha(ol.S1(1.0f, 0.0f, f6));
                d48Var.s.setAlpha(ol.S1(0.0f, 1.0f, f6));
                return;
            case 20:
                cd8 cd8Var = (cd8) obj;
                AnimatorSet animatorSet4 = cd8Var.L;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    cd8Var.L = null;
                    if (!z3) {
                        cd8Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                je8 je8Var = (je8) obj;
                if (animator.equals(je8Var.l0)) {
                    if (!z3) {
                        je8Var.a0.setVisibility(4);
                        je8Var.b0.setVisibility(4);
                    }
                    je8Var.l0 = null;
                    return;
                }
                return;
            case 22:
                tj8 tj8Var = (tj8) obj;
                ((zn2) tj8Var).E.n1.e();
                if (z3) {
                    tj8Var.x.accept(Integer.valueOf(tj8Var.s));
                }
                if (tj8Var.getParent() != null) {
                    ((ViewGroup) tj8Var.getParent()).removeView(tj8Var);
                    return;
                }
                return;
            case 23:
                on8 on8Var = (on8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                on8Var.F = f7;
                return;
            case 24:
                tp8 tp8Var = (tp8) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                tp8Var.P = f7;
                tp8Var.f.invalidate();
                rp8 rp8Var = tp8Var.h;
                if (rp8Var != null) {
                    rp8Var.invalidate();
                    return;
                }
                return;
            case 25:
                hx8 hx8Var = (hx8) obj;
                ProfileActivity profileActivity = hx8Var.n;
                if (hx8Var.h) {
                    hra hraVar = profileActivity.U0;
                    if (hraVar != null) {
                        hraVar.setClickable(false);
                    }
                } else {
                    hx8Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.Z6;
                profileActivity.i4(false);
                return;
            case 26:
                q29 q29Var = (q29) obj;
                if (z3) {
                    q29Var.c.setVisibility(8);
                    return;
                } else {
                    q29Var.f.setVisibility(8);
                    return;
                }
            case 27:
                if (!z3) {
                    ((xi9) obj).x.setVisibility(8);
                    return;
                }
                return;
            case 28:
                z1a z1aVar = (z1a) obj;
                if (animator == z1aVar.H) {
                    if (!z3) {
                        f7 = 0.0f;
                    }
                    z1aVar.G = f7;
                    z1aVar.setShown(f7);
                    if (!z3) {
                        z1aVar.setVisibility(8);
                    }
                    z1aVar.b(true);
                    return;
                }
                return;
            default:
                u3a u3aVar = (u3a) obj;
                if (!z3) {
                    f7 = 0.0f;
                }
                u3aVar.w = f7;
                if (u3aVar.T) {
                    u3aVar.O.invalidate();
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
            case 12:
                if (z) {
                    ((rl6) obj).W.setVisibility(0);
                    return;
                }
                return;
            case 18:
                if (z) {
                    ((PasscodeActivity) obj).w.setVisibility(0);
                    return;
                }
                return;
            case 25:
                hx8 hx8Var = (hx8) obj;
                ProfileActivity profileActivity = hx8Var.n;
                hra hraVar = profileActivity.U0;
                if (hraVar != null && !z) {
                    hraVar.setClickable(true);
                }
                profileActivity.X3(true);
                hx8Var.setVisibility(0);
                profileActivity.i4(false);
                return;
            case 26:
                q29 q29Var = (q29) obj;
                ImageView imageView = q29Var.c;
                di2 di2Var = q29Var.f;
                if (z) {
                    di2Var.setAlpha(0.0f);
                    di2Var.setVisibility(0);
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

    public zh4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public zh4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
