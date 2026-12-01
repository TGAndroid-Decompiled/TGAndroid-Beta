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
                AnimatorSet[] animatorSetArr = ((hd) obj).G;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    return;
                }
                return;
            case 5:
                dl0 dl0Var = (dl0) obj;
                AnimatorSet animatorSet2 = dl0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    dl0Var.h = null;
                    return;
                }
                return;
            case 13:
                ((ui1) obj).r = null;
                return;
            case 14:
                ov1 ov1Var = (ov1) obj;
                AnimatorSet animatorSet3 = ov1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ov1Var.W0 = null;
                    return;
                }
                return;
            case 15:
                ((j22) obj).p2 = null;
                return;
            case 16:
                ((ha2) obj).h = null;
                return;
            case 17:
                this.b = true;
                return;
            case 23:
                ((ap2) obj).y = null;
                return;
            case 24:
                ((fv2) obj).x = null;
                return;
            case 25:
                zx2 zx2Var = (zx2) obj;
                AnimatorSet animatorSet4 = zx2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    zx2Var.T = null;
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
        ri1 ri1Var;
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
                a8Var.setTextColor(yn2.f(f3, -1, -9194260));
                a8Var.setIconColor(yn2.f(f3, -1, -9194260));
                return;
            case 1:
                AnimatorSet[] animatorSetArr = ((hd) obj).G;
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
                oVar.r0.setTranslationY(((1.0f - f3) * gl.M(51.0f)) + oVar.q0);
                if (!z3) {
                    oVar.r0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                ((m20) obj).a[this.b ? 1 : 0].setVisibility(8);
                return;
            case 4:
                nc0 nc0Var = (nc0) obj;
                if (!this.b) {
                    nc0Var.setVisibility(4);
                    wj4 wj4Var = ((dc0) nc0Var).H;
                    if (wj4Var.a) {
                        wj4Var.a = false;
                        if (((dc0) wj4Var.d).getParent() != null) {
                            ((WindowManager) wj4Var.c).removeView((dc0) wj4Var.d);
                        }
                        dc0 dc0Var = (dc0) wj4Var.d;
                        dc0Var.F = true;
                        kc0 kc0Var = dc0Var.E;
                        if (kc0Var != null) {
                            if (kc0Var.g) {
                                kc0Var.g = false;
                                kc0Var.b.n(kc0Var.a, kc0Var.e);
                            }
                            dc0Var.E = null;
                        }
                        wj4Var.d = null;
                        ((ViewGroup) wj4Var.b).requestDisallowInterceptTouchEvent(false);
                        wj4Var.b = null;
                        wj4Var.c = null;
                        return;
                    }
                    return;
                }
                return;
            case 5:
                dl0 dl0Var = (dl0) obj;
                AnimatorSet animatorSet2 = dl0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        dl0Var.c.setVisibility(4);
                        return;
                    } else {
                        dl0Var.b.setVisibility(4);
                        return;
                    }
                }
                return;
            case 6:
                vr0 vr0Var = (vr0) obj;
                boolean z4 = this.b;
                if (!z4) {
                    f4 = 0.0f;
                }
                vr0Var.x = f4;
                aoc aocVar = vr0Var.r;
                if (z4) {
                    f = 0.0f;
                } else {
                    f = -42.0f;
                }
                aocVar.setTranslationY(gl.M(f));
                fr0 fr0Var = vr0Var.n;
                if (z4) {
                    f3 = 42.0f;
                }
                fr0Var.setTranslationY(gl.M(f3));
                return;
            case 7:
                rr0 rr0Var = (rr0) obj;
                tec tecVar = rr0Var.h;
                jr0 jr0Var = rr0Var.f;
                mr0 mr0Var = rr0Var.w;
                rr0Var.b = false;
                boolean z5 = this.b;
                if (z5) {
                    int i2 = rr0Var.e;
                    rr0Var.d = i2;
                    rr0Var.a0.E = i2;
                    wja.E(i2);
                }
                int b2 = mr0Var.b();
                if (z5) {
                    tecVar.x1(rr0Var.d);
                    jr0Var.c0();
                    if (mr0Var.b() == b2) {
                        gl.W3(jr0Var);
                    } else {
                        mr0Var.f();
                    }
                }
                rr0Var.r.setVisibility(8);
                int i3 = rr0Var.T;
                if (i3 >= 0) {
                    if (z5 && (m = rr0Var.s.m(i3)) != null) {
                        rr0Var.U = m.getTop();
                    }
                    tecVar.g1(rr0Var.T, (-jr0Var.getPaddingTop()) + rr0Var.U);
                }
                super.onAnimationEnd(animator);
                return;
            case 8:
                ix0 ix0Var = (ix0) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                ix0Var.S0 = f3;
                ix0Var.i();
                return;
            case 9:
                h51 h51Var = (h51) obj;
                if (animator == h51Var.g) {
                    h51Var.g = null;
                    if (this.b) {
                        f3 = 1.0f;
                    }
                    h51Var.j = f3;
                    h51Var.b();
                    return;
                }
                return;
            case 10:
                o51 o51Var = (o51) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                o51Var.Q = f3;
                o51Var.invalidate();
                return;
            case 11:
                dc1 dc1Var = (dc1) obj;
                boolean z6 = this.b;
                if (!z6) {
                    dc1Var.r.setVisibility(8);
                    zb1 zb1Var = dc1Var.N;
                    if (zb1Var != null) {
                        zb1Var.setVisibility(8);
                    }
                }
                if (z6) {
                    dc1Var.f.getEditText().setAllowDrawCursor(true);
                }
                dc1Var.c(z6);
                return;
            case 12:
                ImageView imageView = ((ff1) obj).d;
                if (!this.b) {
                    i = 8;
                }
                imageView.setVisibility(i);
                return;
            case 13:
                ui1 ui1Var = (ui1) obj;
                if (ui1Var.r != null && (ri1Var = ui1Var.n) != null) {
                    if (this.b) {
                        ri1Var.setVisibility(4);
                    } else {
                        ui1Var.s.setVisibility(4);
                    }
                    ui1Var.r = null;
                    return;
                }
                return;
            case 14:
                ov1 ov1Var = (ov1) obj;
                AnimatorSet animatorSet3 = ov1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        ov1Var.J0.setVisibility(4);
                        return;
                    }
                    if (ov1Var.F0) {
                        view = ov1Var.G0;
                    } else {
                        view = ov1Var.E0;
                    }
                    view.setVisibility(4);
                    return;
                }
                return;
            case 15:
                j22 j22Var = (j22) obj;
                if (j22Var.p2 != null && this.b && j22Var.b2) {
                    x12 x12Var = j22Var.H1;
                    if (x12Var == null || x12Var.X()) {
                        j22Var.B2.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ha2 ha2Var = (ha2) obj;
                if (ha2Var.h != null && (radialProgressView = ha2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        ha2Var.f.setVisibility(4);
                    }
                    ha2Var.h = null;
                    return;
                }
                return;
            case 17:
                ab2 ab2Var = (ab2) obj;
                if (!this.b) {
                    ne0 ne0Var = ab2Var.h;
                    ab2Var.h = ab2Var.n;
                    ab2Var.n = ne0Var;
                    ne0Var.setVisibility(8);
                    ab2Var.n.setAlpha(0.0f);
                    ab2Var.h.setVisibility(0);
                    ab2Var.h.setAlpha(1.0f);
                    return;
                }
                return;
            case 18:
                yc2 yc2Var = (yc2) obj;
                fd2 fd2Var = yc2Var.vb;
                int b3 = fd2Var.b();
                int i4 = yc2Var.Db;
                if (i4 != b3) {
                    yc2Var.C0(i4, b3, this.b);
                    return;
                }
                yc2Var.Gb = false;
                fd2Var.b2 = i4;
                return;
            case 19:
                boolean z7 = this.b;
                we2 we2Var = (we2) obj;
                if (animator == we2Var.e) {
                    if (z7) {
                        f3 = 1.0f;
                    }
                    we2Var.d = f3;
                    we2Var.setShown(f3);
                    if (!z7) {
                        we2Var.setVisibility(8);
                    }
                    we2Var.a(true);
                    return;
                }
                return;
            case 20:
                rf2 rf2Var = (rf2) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                rf2Var.V1 = f3;
                rf2Var.y1.setTranslationY((-gl.M(7.0f)) * rf2Var.V1);
                return;
            case 21:
                hm2 hm2Var = (hm2) obj;
                gw gwVar = hm2Var.a;
                boolean z8 = this.b;
                if (z8) {
                    f3 = 1.0f;
                }
                hm2Var.d = f3;
                gwVar.invalidate();
                if (!z8) {
                    i = 8;
                }
                gwVar.setVisibility(i);
                return;
            case 22:
                if (!this.b) {
                    ((p) obj).I.setVisibility(8);
                    return;
                }
                return;
            case 23:
                ap2 ap2Var = (ap2) obj;
                if (ap2Var.y != null && (radialProgressView2 = ap2Var.E) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        ap2Var.w.setVisibility(4);
                    }
                    ap2Var.y = null;
                    return;
                }
                return;
            case 24:
                fv2 fv2Var = (fv2) obj;
                if (fv2Var.x != null && (radialProgressView3 = fv2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        fv2Var.w.setVisibility(4);
                    }
                    fv2Var.x = null;
                    return;
                }
                return;
            case 25:
                zx2 zx2Var = (zx2) obj;
                AnimatorSet animatorSet4 = zx2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    zx2Var.T = null;
                    if (!this.b) {
                        zx2Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                if (this.b) {
                    ((h53) obj).d(false, false, true, false);
                    return;
                }
                return;
            case 27:
                k63 k63Var = (k63) obj;
                a99 a99Var = k63Var.n;
                k63Var.k();
                k63Var.l();
                boolean z9 = this.b;
                k63Var.a(z9);
                k63Var.m.invalidateOutline();
                if (z9) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                k63Var.j = f2;
                if (z9) {
                    k63Var.k = true;
                    k63Var.a.invalidate();
                }
                a99Var.setCustomEmojiEnterProgress(Utilities.i(k63Var.j, 1.0f, 0.0f));
                if (!z9) {
                    a99Var.setImportantForAccessibility(0);
                    a99Var.setSkipDraw(false);
                    k63Var.f();
                    Runtime.getRuntime().gc();
                    byte b4 = k63Var.z;
                    if (b4 == 4 || b4 == 5) {
                        z = false;
                    }
                    a99Var.setCustomEmojiReactionsBackground(z);
                }
                k63Var.D = false;
                return;
            case 28:
                uh3 uh3Var = (uh3) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                uh3Var.e0 = f3;
                uh3Var.b();
                return;
            default:
                c04 c04Var = (c04) obj;
                f04 f04Var = c04Var.O;
                if (f04Var.U && !c04Var.h) {
                    if (!this.b && !c04Var.n) {
                        c04Var.setBackground(null);
                        return;
                    } else if (c04Var.getBackground() == null) {
                        c04Var.setBackground(etb.Y(f04Var.k(), 8, 8));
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
                    ((uh3) this.c).performHapticFeedback(3);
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

    public y7(ab2 ab2Var) {
        this.a = (byte) 17;
        this.c = ab2Var;
    }
}
