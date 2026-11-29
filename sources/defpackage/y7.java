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
import org.telegram.ui.Components.p;
import org.telegram.ui.o;
public final class y7 extends AnimatorListenerAdapter {
    public final byte a;
    public boolean b;
    public final Object c;

    public y7(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 1:
                AnimatorSet[] animatorSetArr = ((ie) obj).G;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    return;
                }
                return;
            case 5:
                sl0 sl0Var = (sl0) obj;
                AnimatorSet animatorSet2 = sl0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    sl0Var.h = null;
                    return;
                }
                return;
            case 13:
                ((gj1) obj).r = null;
                return;
            case 14:
                zv1 zv1Var = (zv1) obj;
                AnimatorSet animatorSet3 = zv1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    zv1Var.W0 = null;
                    return;
                }
                return;
            case 15:
                ((o22) obj).V2 = null;
                return;
            case 16:
                ((ja2) obj).h = null;
                return;
            case 17:
                this.b = true;
                return;
            case 23:
                ((dp2) obj).y = null;
                return;
            case 24:
                ((hv2) obj).x = null;
                return;
            case 25:
                by2 by2Var = (by2) obj;
                AnimatorSet animatorSet4 = by2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    by2Var.T = null;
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
        View m;
        dj1 dj1Var;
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
                a8Var.setTextColor(co2.f(f3, -1, -9194260));
                a8Var.setIconColor(co2.f(f3, -1, -9194260));
                return;
            case 1:
                AnimatorSet[] animatorSetArr = ((ie) obj).G;
                boolean z2 = this.b;
                AnimatorSet animatorSet = animatorSetArr[z2 ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z2 ? 1 : 0] = null;
                    return;
                }
                return;
            case 2:
                o oVar = (o) obj;
                boolean z3 = this.b;
                if (z3) {
                    f3 = 1.0f;
                }
                oVar.a1 = f3;
                oVar.r0.setTranslationY(((1.0f - f3) * hm.L(51.0f)) + oVar.q0);
                if (!z3) {
                    oVar.r0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                ((c30) obj).a[this.b ? 1 : 0].setVisibility(8);
                return;
            case 4:
                dd0 dd0Var = (dd0) obj;
                if (!this.b) {
                    dd0Var.setVisibility(4);
                    bj4 bj4Var = ((tc0) dd0Var).H;
                    if (bj4Var.a) {
                        bj4Var.a = false;
                        if (((tc0) bj4Var.d).getParent() != null) {
                            ((WindowManager) bj4Var.c).removeView((tc0) bj4Var.d);
                        }
                        tc0 tc0Var = (tc0) bj4Var.d;
                        tc0Var.F = true;
                        ad0 ad0Var = tc0Var.E;
                        if (ad0Var != null) {
                            if (ad0Var.g) {
                                ad0Var.g = false;
                                ad0Var.b.n(ad0Var.a, ad0Var.e);
                            }
                            tc0Var.E = null;
                        }
                        bj4Var.d = null;
                        ((ViewGroup) bj4Var.b).requestDisallowInterceptTouchEvent(false);
                        bj4Var.b = null;
                        bj4Var.c = null;
                        return;
                    }
                    return;
                }
                return;
            case 5:
                sl0 sl0Var = (sl0) obj;
                AnimatorSet animatorSet2 = sl0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        sl0Var.c.setVisibility(4);
                        return;
                    } else {
                        sl0Var.b.setVisibility(4);
                        return;
                    }
                }
                return;
            case 6:
                ks0 ks0Var = (ks0) obj;
                boolean z4 = this.b;
                if (!z4) {
                    f4 = 0.0f;
                }
                ks0Var.x = f4;
                wlc wlcVar = ks0Var.r;
                if (z4) {
                    f = 0.0f;
                } else {
                    f = -42.0f;
                }
                wlcVar.setTranslationY(hm.L(f));
                ur0 ur0Var = ks0Var.n;
                if (z4) {
                    f3 = 42.0f;
                }
                ur0Var.setTranslationY(hm.L(f3));
                return;
            case 7:
                gs0 gs0Var = (gs0) obj;
                qcc qccVar = gs0Var.h;
                yr0 yr0Var = gs0Var.f;
                bs0 bs0Var = gs0Var.w;
                gs0Var.b = false;
                boolean z5 = this.b;
                if (z5) {
                    int i2 = gs0Var.e;
                    gs0Var.d = i2;
                    gs0Var.a0.E = i2;
                    rha.E(i2);
                }
                int b2 = bs0Var.b();
                if (z5) {
                    qccVar.x1(gs0Var.d);
                    yr0Var.c0();
                    if (bs0Var.b() == b2) {
                        hm.V3(yr0Var);
                    } else {
                        bs0Var.f();
                    }
                }
                gs0Var.r.setVisibility(8);
                int i3 = gs0Var.T;
                if (i3 >= 0) {
                    if (z5 && (m = gs0Var.s.m(i3)) != null) {
                        gs0Var.U = m.getTop();
                    }
                    qccVar.g1(gs0Var.T, (-yr0Var.getPaddingTop()) + gs0Var.U);
                }
                super.onAnimationEnd(animator);
                return;
            case 8:
                wx0 wx0Var = (wx0) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                wx0Var.S0 = f3;
                wx0Var.i();
                return;
            case 9:
                v51 v51Var = (v51) obj;
                if (animator == v51Var.g) {
                    v51Var.g = null;
                    if (this.b) {
                        f3 = 1.0f;
                    }
                    v51Var.j = f3;
                    v51Var.b();
                    return;
                }
                return;
            case 10:
                c61 c61Var = (c61) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                c61Var.Q = f3;
                c61Var.invalidate();
                return;
            case 11:
                rc1 rc1Var = (rc1) obj;
                boolean z6 = this.b;
                if (!z6) {
                    rc1Var.r.setVisibility(8);
                    nc1 nc1Var = rc1Var.N;
                    if (nc1Var != null) {
                        nc1Var.setVisibility(8);
                    }
                }
                if (z6) {
                    rc1Var.f.getEditText().setAllowDrawCursor(true);
                }
                rc1Var.c(z6);
                return;
            case 12:
                ImageView imageView = ((rf1) obj).d;
                if (!this.b) {
                    i = 8;
                }
                imageView.setVisibility(i);
                return;
            case 13:
                gj1 gj1Var = (gj1) obj;
                if (gj1Var.r != null && (dj1Var = gj1Var.n) != null) {
                    if (this.b) {
                        dj1Var.setVisibility(4);
                    } else {
                        gj1Var.s.setVisibility(4);
                    }
                    gj1Var.r = null;
                    return;
                }
                return;
            case 14:
                zv1 zv1Var = (zv1) obj;
                AnimatorSet animatorSet3 = zv1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        zv1Var.J0.setVisibility(4);
                        return;
                    }
                    if (zv1Var.F0) {
                        view = zv1Var.G0;
                    } else {
                        view = zv1Var.E0;
                    }
                    view.setVisibility(4);
                    return;
                }
                return;
            case 15:
                o22 o22Var = (o22) obj;
                if (o22Var.V2 != null) {
                    if (this.b) {
                        if (o22Var.P2) {
                            g22 g22Var = o22Var.v2;
                            if (g22Var == null || g22Var.M()) {
                                o22Var.u3.setVisibility(4);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    r7 r7Var = o22Var.b3;
                    if (r7Var != null) {
                        r7Var.setVisibility(4);
                    }
                    if (o22Var.N2 != 0 || !o22Var.n3) {
                        o22Var.X2.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ja2 ja2Var = (ja2) obj;
                if (ja2Var.h != null && (radialProgressView = ja2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        ja2Var.f.setVisibility(4);
                    }
                    ja2Var.h = null;
                    return;
                }
                return;
            case 17:
                cb2 cb2Var = (cb2) obj;
                if (!this.b) {
                    df0 df0Var = cb2Var.h;
                    cb2Var.h = cb2Var.n;
                    cb2Var.n = df0Var;
                    df0Var.setVisibility(8);
                    cb2Var.n.setAlpha(0.0f);
                    cb2Var.h.setVisibility(0);
                    cb2Var.h.setAlpha(1.0f);
                    return;
                }
                return;
            case 18:
                bd2 bd2Var = (bd2) obj;
                id2 id2Var = bd2Var.vb;
                int b3 = id2Var.b();
                int i4 = bd2Var.Db;
                if (i4 != b3) {
                    bd2Var.C0(i4, b3, this.b);
                    return;
                }
                bd2Var.Gb = false;
                id2Var.b2 = i4;
                return;
            case 19:
                boolean z7 = this.b;
                ze2 ze2Var = (ze2) obj;
                if (animator == ze2Var.e) {
                    if (z7) {
                        f3 = 1.0f;
                    }
                    ze2Var.d = f3;
                    ze2Var.setShown(f3);
                    if (!z7) {
                        ze2Var.setVisibility(8);
                    }
                    ze2Var.a(true);
                    return;
                }
                return;
            case 20:
                uf2 uf2Var = (uf2) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                uf2Var.Z1 = f3;
                uf2Var.C1.setTranslationY((-hm.L(7.0f)) * uf2Var.Z1);
                return;
            case 21:
                lm2 lm2Var = (lm2) obj;
                hx hxVar = lm2Var.a;
                boolean z8 = this.b;
                if (z8) {
                    f3 = 1.0f;
                }
                lm2Var.d = f3;
                hxVar.invalidate();
                if (!z8) {
                    i = 8;
                }
                hxVar.setVisibility(i);
                return;
            case 22:
                if (!this.b) {
                    ((p) obj).I.setVisibility(8);
                    return;
                }
                return;
            case 23:
                dp2 dp2Var = (dp2) obj;
                if (dp2Var.y != null && (radialProgressView2 = dp2Var.E) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        dp2Var.w.setVisibility(4);
                    }
                    dp2Var.y = null;
                    return;
                }
                return;
            case 24:
                hv2 hv2Var = (hv2) obj;
                if (hv2Var.x != null && (radialProgressView3 = hv2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        hv2Var.w.setVisibility(4);
                    }
                    hv2Var.x = null;
                    return;
                }
                return;
            case 25:
                by2 by2Var = (by2) obj;
                AnimatorSet animatorSet4 = by2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    by2Var.T = null;
                    if (!this.b) {
                        by2Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                if (this.b) {
                    ((i53) obj).d(false, false, true, false);
                    return;
                }
                return;
            case 27:
                l63 l63Var = (l63) obj;
                x69 x69Var = l63Var.n;
                l63Var.k();
                l63Var.l();
                boolean z9 = this.b;
                l63Var.a(z9);
                l63Var.m.invalidateOutline();
                if (z9) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                l63Var.j = f2;
                if (z9) {
                    l63Var.k = true;
                    l63Var.a.invalidate();
                }
                x69Var.setCustomEmojiEnterProgress(Utilities.i(l63Var.j, 1.0f, 0.0f));
                if (!z9) {
                    x69Var.setImportantForAccessibility(0);
                    x69Var.setSkipDraw(false);
                    l63Var.f();
                    Runtime.getRuntime().gc();
                    byte b4 = l63Var.z;
                    if (b4 == 4 || b4 == 5) {
                        z = false;
                    }
                    x69Var.setCustomEmojiReactionsBackground(z);
                }
                l63Var.D = false;
                return;
            case 28:
                yh3 yh3Var = (yh3) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                yh3Var.e0 = f3;
                yh3Var.b();
                return;
            default:
                zz3 zz3Var = (zz3) obj;
                c04 c04Var = zz3Var.O;
                if (c04Var.U && !zz3Var.h) {
                    if (!this.b && !zz3Var.n) {
                        zz3Var.setBackground(null);
                        return;
                    } else if (zz3Var.getBackground() == null) {
                        zz3Var.setBackground(brb.Y(c04Var.k(), 8, 8));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 28:
                super.onAnimationStart(animator);
                try {
                    ((yh3) this.c).performHapticFeedback(3);
                    return;
                } catch (Exception unused) {
                    return;
                }
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public y7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public y7(cb2 cb2Var) {
        this.a = (byte) 17;
        this.c = cb2Var;
    }
}
