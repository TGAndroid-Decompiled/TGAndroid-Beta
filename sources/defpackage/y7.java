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
                ((vj1) obj).n = null;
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
                ((w22) obj).s2 = null;
                return;
            case 15:
                ((bb2) obj).h = null;
                return;
            case 16:
                this.b = true;
                return;
            case 22:
                ((up2) obj).y = null;
                return;
            case 23:
                ((cw2) obj).x = null;
                return;
            case 24:
                sy2 sy2Var = (sy2) obj;
                AnimatorSet animatorSet4 = sy2Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    sy2Var.W = null;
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
        rj1 rj1Var;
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
                a8Var.setTextColor(so2.f(f3, -1, -9194260));
                a8Var.setIconColor(so2.f(f3, -1, -9194260));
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
                    tm4 tm4Var = ((ud0) de0Var).K;
                    if (tm4Var.b) {
                        tm4Var.b = false;
                        if (((ud0) tm4Var.e).getParent() != null) {
                            ((WindowManager) tm4Var.d).removeView((ud0) tm4Var.e);
                        }
                        ud0 ud0Var = (ud0) tm4Var.e;
                        ud0Var.I = true;
                        yd0 yd0Var = ud0Var.H;
                        if (yd0Var != null) {
                            if (yd0Var.g) {
                                yd0Var.g = false;
                                yd0Var.b.n(yd0Var.a, yd0Var.e);
                            }
                            ud0Var.H = null;
                        }
                        tm4Var.e = null;
                        ((ViewGroup) tm4Var.c).requestDisallowInterceptTouchEvent(false);
                        tm4Var.c = null;
                        tm4Var.d = null;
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
                pjf pjfVar = ft0Var.r;
                if (z4) {
                    f = 0.0f;
                } else {
                    f = -42.0f;
                }
                pjfVar.setTranslationY(nm.M(f));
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
                m61 m61Var = (m61) obj;
                if (animator == m61Var.g) {
                    m61Var.g = null;
                    if (this.b) {
                        f3 = 1.0f;
                    }
                    m61Var.j = f3;
                    m61Var.b();
                    return;
                }
                return;
            case 9:
                w61 w61Var = (w61) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                w61Var.T = f3;
                w61Var.invalidate();
                return;
            case 10:
                fd1 fd1Var = (fd1) obj;
                boolean z5 = this.b;
                if (!z5) {
                    fd1Var.r.setVisibility(8);
                    bd1 bd1Var = fd1Var.Q;
                    if (bd1Var != null) {
                        bd1Var.setVisibility(8);
                    }
                }
                if (z5) {
                    fd1Var.f.getEditText().setAllowDrawCursor(true);
                }
                fd1Var.c(z5);
                return;
            case 11:
                ImageView imageView = ((jg1) obj).d;
                if (!this.b) {
                    i = 8;
                }
                imageView.setVisibility(i);
                return;
            case 12:
                vj1 vj1Var = (vj1) obj;
                if (vj1Var.n != null && (rj1Var = vj1Var.h) != null) {
                    if (this.b) {
                        rj1Var.setVisibility(4);
                    } else {
                        vj1Var.r.setVisibility(4);
                    }
                    vj1Var.n = null;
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
                w22 w22Var = (w22) obj;
                if (w22Var.s2 != null && this.b && w22Var.e2) {
                    k22 k22Var = w22Var.K1;
                    if (k22Var == null || k22Var.Y()) {
                        w22Var.E2.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                bb2 bb2Var = (bb2) obj;
                if (bb2Var.h != null && (radialProgressView = bb2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        bb2Var.f.setVisibility(4);
                    }
                    bb2Var.h = null;
                    return;
                }
                return;
            case 16:
                tb2 tb2Var = (tb2) obj;
                if (!this.b) {
                    cg0 cg0Var = tb2Var.h;
                    tb2Var.h = tb2Var.n;
                    tb2Var.n = cg0Var;
                    cg0Var.setVisibility(8);
                    tb2Var.n.setAlpha(0.0f);
                    tb2Var.h.setVisibility(0);
                    tb2Var.h.setAlpha(1.0f);
                    return;
                }
                return;
            case 17:
                pd2 pd2Var = (pd2) obj;
                wd2 wd2Var = pd2Var.Vb;
                int b2 = wd2Var.b();
                int i2 = pd2Var.dc;
                if (i2 != b2) {
                    pd2Var.D0(i2, b2, this.b);
                    return;
                }
                pd2Var.gc = false;
                wd2Var.d2 = i2;
                return;
            case 18:
                boolean z6 = this.b;
                pf2 pf2Var = (pf2) obj;
                if (animator == pf2Var.e) {
                    if (z6) {
                        f3 = 1.0f;
                    }
                    pf2Var.d = f3;
                    pf2Var.setShown(f3);
                    if (!z6) {
                        pf2Var.setVisibility(8);
                    }
                    pf2Var.a(true);
                    return;
                }
                return;
            case 19:
                ig2 ig2Var = (ig2) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                ig2Var.Y1 = f3;
                ig2Var.B1.setTranslationY((-nm.M(7.0f)) * ig2Var.Y1);
                return;
            case 20:
                zm2 zm2Var = (zm2) obj;
                qx qxVar = zm2Var.a;
                boolean z7 = this.b;
                if (z7) {
                    f3 = 1.0f;
                }
                zm2Var.d = f3;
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
                up2 up2Var = (up2) obj;
                if (up2Var.y != null && (radialProgressView2 = up2Var.H) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        up2Var.w.setVisibility(4);
                    }
                    up2Var.y = null;
                    return;
                }
                return;
            case 23:
                cw2 cw2Var = (cw2) obj;
                if (cw2Var.x != null && (radialProgressView3 = cw2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        cw2Var.w.setVisibility(4);
                    }
                    cw2Var.x = null;
                    return;
                }
                return;
            case 24:
                sy2 sy2Var = (sy2) obj;
                AnimatorSet animatorSet4 = sy2Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    sy2Var.W = null;
                    if (!this.b) {
                        sy2Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                if (this.b) {
                    ((z53) obj).d(false, false, true, false);
                    return;
                }
                return;
            case 26:
                c73 c73Var = (c73) obj;
                ne9 ne9Var = c73Var.n;
                c73Var.k();
                c73Var.l();
                boolean z8 = this.b;
                c73Var.a(z8);
                c73Var.m.invalidateOutline();
                if (z8) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                c73Var.j = f2;
                if (z8) {
                    c73Var.k = true;
                    c73Var.a.invalidate();
                }
                ne9Var.setCustomEmojiEnterProgress(Utilities.i(c73Var.j, 1.0f, 0.0f));
                if (!z8) {
                    ne9Var.setImportantForAccessibility(0);
                    ne9Var.setSkipDraw(false);
                    c73Var.f();
                    Runtime.getRuntime().gc();
                    byte b3 = c73Var.z;
                    if (b3 == 4 || b3 == 5) {
                        z = false;
                    }
                    ne9Var.setCustomEmojiReactionsBackground(z);
                }
                c73Var.D = false;
                return;
            case 27:
                ak3 ak3Var = (ak3) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                ak3Var.h0 = f3;
                ak3Var.b();
                return;
            case 28:
                o24 o24Var = (o24) obj;
                r24 r24Var = o24Var.R;
                if (r24Var.a0 && !o24Var.h) {
                    if (!this.b && !o24Var.n) {
                        o24Var.setBackground(null);
                        return;
                    } else if (o24Var.getBackground() == null) {
                        o24Var.setBackground(yle.W(r24Var.k(), 8, 8));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                ck4 ck4Var = (ck4) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                ck4Var.s = f3;
                ck4Var.invalidate();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 27:
                super.onAnimationStart(animator);
                try {
                    ((ak3) this.c).performHapticFeedback(3);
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

    public y7(tb2 tb2Var) {
        this.a = (byte) 16;
        this.c = tb2Var;
    }
}
