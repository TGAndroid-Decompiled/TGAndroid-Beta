package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.q;
import org.telegram.ui.l;
public final class y7 extends AnimatorListenerAdapter {
    public final byte a;
    public boolean b;
    public final Object c;

    public y7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 1:
                AnimatorSet[] animatorSetArr = ((ze) obj).J;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    return;
                }
                return;
            case 5:
                tm0 tm0Var = (tm0) obj;
                AnimatorSet animatorSet2 = tm0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    tm0Var.h = null;
                    return;
                }
                return;
            case 12:
                ((uj1) obj).n = null;
                return;
            case 13:
                yv1 yv1Var = (yv1) obj;
                AnimatorSet animatorSet3 = yv1Var.a1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    yv1Var.a1 = null;
                    return;
                }
                return;
            case 14:
                ((v22) obj).s2 = null;
                return;
            case 15:
                ((ab2) obj).h = null;
                return;
            case 16:
                this.b = true;
                return;
            case 22:
                ((tp2) obj).y = null;
                return;
            case 23:
                ((bw2) obj).x = null;
                return;
            case 24:
                qy2 qy2Var = (qy2) obj;
                AnimatorSet animatorSet4 = qy2Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    qy2Var.W = null;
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
        float f;
        qj1 qj1Var;
        View view;
        RadialProgressView radialProgressView;
        RadialProgressView radialProgressView2;
        RadialProgressView radialProgressView3;
        float f2;
        byte b = this.a;
        boolean z = true;
        int i = 0;
        float f3 = 0.0f;
        float f4 = 1.0f;
        Object obj = this.c;
        switch (b) {
            case 0:
                a8 a8Var = (a8) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                a8Var.setTextColor(ro2.f(f3, -1, -9194260));
                a8Var.setIconColor(ro2.f(f3, -1, -9194260));
                return;
            case 1:
                AnimatorSet[] animatorSetArr = ((ze) obj).J;
                boolean z2 = this.b;
                AnimatorSet animatorSet = animatorSetArr[z2 ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z2 ? 1 : 0] = null;
                    return;
                }
                return;
            case 2:
                l lVar = (l) obj;
                boolean z3 = this.b;
                if (z3) {
                    f3 = 1.0f;
                }
                lVar.d1 = f3;
                lVar.u0.setTranslationY(((1.0f - f3) * nm.M(51.0f)) + lVar.t0);
                if (!z3) {
                    lVar.u0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                ((d40) obj).a[this.b ? 1 : 0].setVisibility(8);
                return;
            case 4:
                de0 de0Var = (de0) obj;
                if (!this.b) {
                    de0Var.setVisibility(4);
                    sm4 sm4Var = ((ud0) de0Var).K;
                    if (sm4Var.b) {
                        sm4Var.b = false;
                        if (((ud0) sm4Var.e).getParent() != null) {
                            ((WindowManager) sm4Var.d).removeView((ud0) sm4Var.e);
                        }
                        ud0 ud0Var = (ud0) sm4Var.e;
                        ud0Var.I = true;
                        yd0 yd0Var = ud0Var.H;
                        if (yd0Var != null) {
                            if (yd0Var.g) {
                                yd0Var.g = false;
                                yd0Var.b.n(yd0Var.a, yd0Var.e);
                            }
                            ud0Var.H = null;
                        }
                        sm4Var.e = null;
                        ((ViewGroup) sm4Var.c).requestDisallowInterceptTouchEvent(false);
                        sm4Var.c = null;
                        sm4Var.d = null;
                        return;
                    }
                    return;
                }
                return;
            case 5:
                tm0 tm0Var = (tm0) obj;
                AnimatorSet animatorSet2 = tm0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        tm0Var.c.setVisibility(4);
                        return;
                    } else {
                        tm0Var.b.setVisibility(4);
                        return;
                    }
                }
                return;
            case 6:
                ft0 ft0Var = (ft0) obj;
                boolean z4 = this.b;
                if (!z4) {
                    f4 = 0.0f;
                }
                ft0Var.x = f4;
                sff sffVar = ft0Var.r;
                if (z4) {
                    f = 0.0f;
                } else {
                    f = -42.0f;
                }
                sffVar.setTranslationY(nm.M(f));
                qs0 qs0Var = ft0Var.n;
                if (z4) {
                    f3 = 42.0f;
                }
                qs0Var.setTranslationY(nm.M(f3));
                return;
            case 7:
                ny0 ny0Var = (ny0) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                ny0Var.V0 = f3;
                ny0Var.h();
                return;
            case 8:
                l61 l61Var = (l61) obj;
                if (animator == l61Var.g) {
                    l61Var.g = null;
                    if (this.b) {
                        f3 = 1.0f;
                    }
                    l61Var.j = f3;
                    l61Var.b();
                    return;
                }
                return;
            case 9:
                v61 v61Var = (v61) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                v61Var.T = f3;
                v61Var.invalidate();
                return;
            case 10:
                ed1 ed1Var = (ed1) obj;
                boolean z5 = this.b;
                if (!z5) {
                    ed1Var.r.setVisibility(8);
                    ad1 ad1Var = ed1Var.Q;
                    if (ad1Var != null) {
                        ad1Var.setVisibility(8);
                    }
                }
                if (z5) {
                    ed1Var.f.getEditText().setAllowDrawCursor(true);
                }
                ed1Var.c(z5);
                return;
            case 11:
                ImageView imageView = ((ig1) obj).d;
                if (!this.b) {
                    i = 8;
                }
                imageView.setVisibility(i);
                return;
            case 12:
                uj1 uj1Var = (uj1) obj;
                if (uj1Var.n != null && (qj1Var = uj1Var.h) != null) {
                    if (this.b) {
                        qj1Var.setVisibility(4);
                    } else {
                        uj1Var.r.setVisibility(4);
                    }
                    uj1Var.n = null;
                    return;
                }
                return;
            case 13:
                yv1 yv1Var = (yv1) obj;
                AnimatorSet animatorSet3 = yv1Var.a1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        yv1Var.N0.setVisibility(4);
                        return;
                    }
                    if (yv1Var.J0) {
                        view = yv1Var.K0;
                    } else {
                        view = yv1Var.I0;
                    }
                    view.setVisibility(4);
                    return;
                }
                return;
            case 14:
                v22 v22Var = (v22) obj;
                if (v22Var.s2 != null && this.b && v22Var.e2) {
                    j22 j22Var = v22Var.K1;
                    if (j22Var == null || j22Var.X()) {
                        v22Var.E2.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ab2 ab2Var = (ab2) obj;
                if (ab2Var.h != null && (radialProgressView = ab2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        ab2Var.f.setVisibility(4);
                    }
                    ab2Var.h = null;
                    return;
                }
                return;
            case 16:
                sb2 sb2Var = (sb2) obj;
                if (!this.b) {
                    cg0 cg0Var = sb2Var.h;
                    sb2Var.h = sb2Var.n;
                    sb2Var.n = cg0Var;
                    cg0Var.setVisibility(8);
                    sb2Var.n.setAlpha(0.0f);
                    sb2Var.h.setVisibility(0);
                    sb2Var.h.setAlpha(1.0f);
                    return;
                }
                return;
            case 17:
                od2 od2Var = (od2) obj;
                vd2 vd2Var = od2Var.Hb;
                int b2 = vd2Var.b();
                int i2 = od2Var.Pb;
                if (i2 != b2) {
                    od2Var.D0(i2, b2, this.b);
                    return;
                }
                od2Var.Sb = false;
                vd2Var.d2 = i2;
                return;
            case 18:
                boolean z6 = this.b;
                of2 of2Var = (of2) obj;
                if (animator == of2Var.e) {
                    if (z6) {
                        f3 = 1.0f;
                    }
                    of2Var.d = f3;
                    of2Var.setShown(f3);
                    if (!z6) {
                        of2Var.setVisibility(8);
                    }
                    of2Var.a(true);
                    return;
                }
                return;
            case 19:
                hg2 hg2Var = (hg2) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                hg2Var.Y1 = f3;
                hg2Var.B1.setTranslationY((-nm.M(7.0f)) * hg2Var.Y1);
                return;
            case 20:
                ym2 ym2Var = (ym2) obj;
                qx qxVar = ym2Var.a;
                boolean z7 = this.b;
                if (z7) {
                    f3 = 1.0f;
                }
                ym2Var.d = f3;
                qxVar.invalidate();
                if (!z7) {
                    i = 8;
                }
                qxVar.setVisibility(i);
                return;
            case 21:
                if (!this.b) {
                    ((q) obj).L.setVisibility(8);
                    return;
                }
                return;
            case 22:
                tp2 tp2Var = (tp2) obj;
                if (tp2Var.y != null && (radialProgressView2 = tp2Var.H) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        tp2Var.w.setVisibility(4);
                    }
                    tp2Var.y = null;
                    return;
                }
                return;
            case 23:
                bw2 bw2Var = (bw2) obj;
                if (bw2Var.x != null && (radialProgressView3 = bw2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        bw2Var.w.setVisibility(4);
                    }
                    bw2Var.x = null;
                    return;
                }
                return;
            case 24:
                qy2 qy2Var = (qy2) obj;
                AnimatorSet animatorSet4 = qy2Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    qy2Var.W = null;
                    if (!this.b) {
                        qy2Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                if (this.b) {
                    ((y53) obj).d(false, false, true, false);
                    return;
                }
                return;
            case 26:
                b73 b73Var = (b73) obj;
                vc9 vc9Var = b73Var.n;
                b73Var.k();
                b73Var.l();
                boolean z8 = this.b;
                b73Var.a(z8);
                b73Var.m.invalidateOutline();
                if (z8) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                b73Var.j = f2;
                if (z8) {
                    b73Var.k = true;
                    b73Var.a.invalidate();
                }
                vc9Var.setCustomEmojiEnterProgress(Utilities.i(b73Var.j, 1.0f, 0.0f));
                if (!z8) {
                    vc9Var.setImportantForAccessibility(0);
                    vc9Var.setSkipDraw(false);
                    b73Var.f();
                    Runtime.getRuntime().gc();
                    byte b3 = b73Var.z;
                    if (b3 == 4 || b3 == 5) {
                        z = false;
                    }
                    vc9Var.setCustomEmojiReactionsBackground(z);
                }
                b73Var.D = false;
                return;
            case 27:
                zj3 zj3Var = (zj3) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                zj3Var.h0 = f3;
                zj3Var.b();
                return;
            case 28:
                n24 n24Var = (n24) obj;
                q24 q24Var = n24Var.R;
                if (q24Var.a0 && !n24Var.h) {
                    if (!this.b && !n24Var.n) {
                        n24Var.setBackground(null);
                        return;
                    } else if (n24Var.getBackground() == null) {
                        n24Var.setBackground(aje.W(q24Var.k(), 8, 8));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                bk4 bk4Var = (bk4) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                bk4Var.s = f3;
                bk4Var.invalidate();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 27:
                super.onAnimationStart(animator);
                try {
                    ((zj3) this.c).performHapticFeedback(3);
                    return;
                } catch (Exception unused) {
                    return;
                }
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public y7(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public y7(sb2 sb2Var) {
        this.a = (byte) 16;
        this.c = sb2Var;
    }
}
