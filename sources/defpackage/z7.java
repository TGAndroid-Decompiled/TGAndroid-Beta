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
public final class z7 extends AnimatorListenerAdapter {
    public final byte a;
    public boolean b;
    public final Object c;

    public z7(byte b, Object obj, boolean z) {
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
                AnimatorSet[] animatorSetArr = ((qd) obj).G;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    return;
                }
                return;
            case 5:
                ql0 ql0Var = (ql0) obj;
                AnimatorSet animatorSet2 = ql0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ql0Var.h = null;
                    return;
                }
                return;
            case 13:
                ((hj1) obj).r = null;
                return;
            case 14:
                bw1 bw1Var = (bw1) obj;
                AnimatorSet animatorSet3 = bw1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    bw1Var.W0 = null;
                    return;
                }
                return;
            case 15:
                ((w22) obj).p2 = null;
                return;
            case 16:
                ((ua2) obj).h = null;
                return;
            case 17:
                this.b = true;
                return;
            case 23:
                ((op2) obj).y = null;
                return;
            case 24:
                ((yv2) obj).x = null;
                return;
            case 25:
                sy2 sy2Var = (sy2) obj;
                AnimatorSet animatorSet4 = sy2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    sy2Var.T = null;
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
        ej1 ej1Var;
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
                b8 b8Var = (b8) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                b8Var.setTextColor(mo2.f(f3, -1, -9194260));
                b8Var.setIconColor(mo2.f(f3, -1, -9194260));
                return;
            case 1:
                AnimatorSet[] animatorSetArr = ((qd) obj).G;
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
                oVar.r0.setTranslationY(((1.0f - f3) * pl.M(51.0f)) + oVar.q0);
                if (!z3) {
                    oVar.r0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                ((a30) obj).a[this.b ? 1 : 0].setVisibility(8);
                return;
            case 4:
                bd0 bd0Var = (bd0) obj;
                if (!this.b) {
                    bd0Var.setVisibility(4);
                    bl4 bl4Var = ((rc0) bd0Var).H;
                    if (bl4Var.a) {
                        bl4Var.a = false;
                        if (((rc0) bl4Var.d).getParent() != null) {
                            ((WindowManager) bl4Var.c).removeView((rc0) bl4Var.d);
                        }
                        rc0 rc0Var = (rc0) bl4Var.d;
                        rc0Var.F = true;
                        yc0 yc0Var = rc0Var.E;
                        if (yc0Var != null) {
                            if (yc0Var.g) {
                                yc0Var.g = false;
                                yc0Var.b.n(yc0Var.a, yc0Var.e);
                            }
                            rc0Var.E = null;
                        }
                        bl4Var.d = null;
                        ((ViewGroup) bl4Var.b).requestDisallowInterceptTouchEvent(false);
                        bl4Var.b = null;
                        bl4Var.c = null;
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ql0 ql0Var = (ql0) obj;
                AnimatorSet animatorSet2 = ql0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        ql0Var.c.setVisibility(4);
                        return;
                    } else {
                        ql0Var.b.setVisibility(4);
                        return;
                    }
                }
                return;
            case 6:
                is0 is0Var = (is0) obj;
                boolean z4 = this.b;
                if (!z4) {
                    f4 = 0.0f;
                }
                is0Var.x = f4;
                lqc lqcVar = is0Var.r;
                if (z4) {
                    f = 0.0f;
                } else {
                    f = -42.0f;
                }
                lqcVar.setTranslationY(pl.M(f));
                sr0 sr0Var = is0Var.n;
                if (z4) {
                    f3 = 42.0f;
                }
                sr0Var.setTranslationY(pl.M(f3));
                return;
            case 7:
                es0 es0Var = (es0) obj;
                dhc dhcVar = es0Var.h;
                wr0 wr0Var = es0Var.f;
                zr0 zr0Var = es0Var.w;
                es0Var.b = false;
                boolean z5 = this.b;
                if (z5) {
                    int i2 = es0Var.e;
                    es0Var.d = i2;
                    es0Var.a0.E = i2;
                    tla.E(i2);
                }
                int b2 = zr0Var.b();
                if (z5) {
                    dhcVar.x1(es0Var.d);
                    wr0Var.c0();
                    if (zr0Var.b() == b2) {
                        pl.X3(wr0Var);
                    } else {
                        zr0Var.f();
                    }
                }
                es0Var.r.setVisibility(8);
                int i3 = es0Var.T;
                if (i3 >= 0) {
                    if (z5 && (m = es0Var.s.m(i3)) != null) {
                        es0Var.U = m.getTop();
                    }
                    dhcVar.g1(es0Var.T, (-wr0Var.getPaddingTop()) + es0Var.U);
                }
                super.onAnimationEnd(animator);
                return;
            case 8:
                vx0 vx0Var = (vx0) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                vx0Var.S0 = f3;
                vx0Var.h();
                return;
            case 9:
                u51 u51Var = (u51) obj;
                if (animator == u51Var.g) {
                    u51Var.g = null;
                    if (this.b) {
                        f3 = 1.0f;
                    }
                    u51Var.j = f3;
                    u51Var.b();
                    return;
                }
                return;
            case 10:
                b61 b61Var = (b61) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                b61Var.Q = f3;
                b61Var.invalidate();
                return;
            case 11:
                qc1 qc1Var = (qc1) obj;
                boolean z6 = this.b;
                if (!z6) {
                    qc1Var.r.setVisibility(8);
                    mc1 mc1Var = qc1Var.N;
                    if (mc1Var != null) {
                        mc1Var.setVisibility(8);
                    }
                }
                if (z6) {
                    qc1Var.f.getEditText().setAllowDrawCursor(true);
                }
                qc1Var.c(z6);
                return;
            case 12:
                ImageView imageView = ((sf1) obj).d;
                if (!this.b) {
                    i = 8;
                }
                imageView.setVisibility(i);
                return;
            case 13:
                hj1 hj1Var = (hj1) obj;
                if (hj1Var.r != null && (ej1Var = hj1Var.n) != null) {
                    if (this.b) {
                        ej1Var.setVisibility(4);
                    } else {
                        hj1Var.s.setVisibility(4);
                    }
                    hj1Var.r = null;
                    return;
                }
                return;
            case 14:
                bw1 bw1Var = (bw1) obj;
                AnimatorSet animatorSet3 = bw1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        bw1Var.J0.setVisibility(4);
                        return;
                    }
                    if (bw1Var.F0) {
                        view = bw1Var.G0;
                    } else {
                        view = bw1Var.E0;
                    }
                    view.setVisibility(4);
                    return;
                }
                return;
            case 15:
                w22 w22Var = (w22) obj;
                if (w22Var.p2 != null && this.b && w22Var.b2) {
                    k22 k22Var = w22Var.H1;
                    if (k22Var == null || k22Var.X()) {
                        w22Var.B2.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ua2 ua2Var = (ua2) obj;
                if (ua2Var.h != null && (radialProgressView = ua2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        ua2Var.f.setVisibility(4);
                    }
                    ua2Var.h = null;
                    return;
                }
                return;
            case 17:
                nb2 nb2Var = (nb2) obj;
                if (!this.b) {
                    bf0 bf0Var = nb2Var.h;
                    nb2Var.h = nb2Var.n;
                    nb2Var.n = bf0Var;
                    bf0Var.setVisibility(8);
                    nb2Var.n.setAlpha(0.0f);
                    nb2Var.h.setVisibility(0);
                    nb2Var.h.setAlpha(1.0f);
                    return;
                }
                return;
            case 18:
                ld2 ld2Var = (ld2) obj;
                sd2 sd2Var = ld2Var.yb;
                int b3 = sd2Var.b();
                int i4 = ld2Var.Gb;
                if (i4 != b3) {
                    ld2Var.C0(i4, b3, this.b);
                    return;
                }
                ld2Var.Jb = false;
                sd2Var.b2 = i4;
                return;
            case 19:
                boolean z7 = this.b;
                jf2 jf2Var = (jf2) obj;
                if (animator == jf2Var.e) {
                    if (z7) {
                        f3 = 1.0f;
                    }
                    jf2Var.d = f3;
                    jf2Var.setShown(f3);
                    if (!z7) {
                        jf2Var.setVisibility(8);
                    }
                    jf2Var.a(true);
                    return;
                }
                return;
            case 20:
                eg2 eg2Var = (eg2) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                eg2Var.V1 = f3;
                eg2Var.y1.setTranslationY((-pl.M(7.0f)) * eg2Var.V1);
                return;
            case 21:
                vm2 vm2Var = (vm2) obj;
                uw uwVar = vm2Var.a;
                boolean z8 = this.b;
                if (z8) {
                    f3 = 1.0f;
                }
                vm2Var.d = f3;
                uwVar.invalidate();
                if (!z8) {
                    i = 8;
                }
                uwVar.setVisibility(i);
                return;
            case 22:
                if (!this.b) {
                    ((p) obj).I.setVisibility(8);
                    return;
                }
                return;
            case 23:
                op2 op2Var = (op2) obj;
                if (op2Var.y != null && (radialProgressView2 = op2Var.E) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        op2Var.w.setVisibility(4);
                    }
                    op2Var.y = null;
                    return;
                }
                return;
            case 24:
                yv2 yv2Var = (yv2) obj;
                if (yv2Var.x != null && (radialProgressView3 = yv2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        yv2Var.w.setVisibility(4);
                    }
                    yv2Var.x = null;
                    return;
                }
                return;
            case 25:
                sy2 sy2Var = (sy2) obj;
                AnimatorSet animatorSet4 = sy2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    sy2Var.T = null;
                    if (!this.b) {
                        sy2Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                if (this.b) {
                    ((a63) obj).d(false, false, true, false);
                    return;
                }
                return;
            case 27:
                d73 d73Var = (d73) obj;
                za9 za9Var = d73Var.n;
                d73Var.k();
                d73Var.l();
                boolean z9 = this.b;
                d73Var.a(z9);
                d73Var.m.invalidateOutline();
                if (z9) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                d73Var.j = f2;
                if (z9) {
                    d73Var.k = true;
                    d73Var.a.invalidate();
                }
                za9Var.setCustomEmojiEnterProgress(Utilities.i(d73Var.j, 1.0f, 0.0f));
                if (!z9) {
                    za9Var.setImportantForAccessibility(0);
                    za9Var.setSkipDraw(false);
                    d73Var.f();
                    Runtime.getRuntime().gc();
                    byte b4 = d73Var.z;
                    if (b4 == 4 || b4 == 5) {
                        z = false;
                    }
                    za9Var.setCustomEmojiReactionsBackground(z);
                }
                d73Var.D = false;
                return;
            case 28:
                ni3 ni3Var = (ni3) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                ni3Var.e0 = f3;
                ni3Var.b();
                return;
            default:
                y04 y04Var = (y04) obj;
                b14 b14Var = y04Var.O;
                if (b14Var.U && !y04Var.h) {
                    if (!this.b && !y04Var.n) {
                        y04Var.setBackground(null);
                        return;
                    } else if (y04Var.getBackground() == null) {
                        y04Var.setBackground(lvb.Y(b14Var.k(), 8, 8));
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
                    ((ni3) this.c).performHapticFeedback(3);
                    return;
                } catch (Exception unused) {
                    return;
                }
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public z7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public z7(nb2 nb2Var) {
        this.a = (byte) 17;
        this.c = nb2Var;
    }
}
