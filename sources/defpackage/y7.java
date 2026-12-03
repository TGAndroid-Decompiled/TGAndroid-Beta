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
                ((ij1) obj).r = null;
                return;
            case 14:
                cw1 cw1Var = (cw1) obj;
                AnimatorSet animatorSet3 = cw1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    cw1Var.W0 = null;
                    return;
                }
                return;
            case 15:
                ((x22) obj).p2 = null;
                return;
            case 16:
                ((va2) obj).h = null;
                return;
            case 17:
                this.b = true;
                return;
            case 23:
                ((op2) obj).y = null;
                return;
            case 24:
                ((zv2) obj).x = null;
                return;
            case 25:
                ty2 ty2Var = (ty2) obj;
                AnimatorSet animatorSet4 = ty2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    ty2Var.T = null;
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
        fj1 fj1Var;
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
                a8Var.setTextColor(mo2.f(f3, -1, -9194260));
                a8Var.setIconColor(mo2.f(f3, -1, -9194260));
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
                    qk4 qk4Var = ((rc0) bd0Var).H;
                    if (qk4Var.a) {
                        qk4Var.a = false;
                        if (((rc0) qk4Var.d).getParent() != null) {
                            ((WindowManager) qk4Var.c).removeView((rc0) qk4Var.d);
                        }
                        rc0 rc0Var = (rc0) qk4Var.d;
                        rc0Var.F = true;
                        yc0 yc0Var = rc0Var.E;
                        if (yc0Var != null) {
                            if (yc0Var.g) {
                                yc0Var.g = false;
                                yc0Var.b.n(yc0Var.a, yc0Var.e);
                            }
                            rc0Var.E = null;
                        }
                        qk4Var.d = null;
                        ((ViewGroup) qk4Var.b).requestDisallowInterceptTouchEvent(false);
                        qk4Var.b = null;
                        qk4Var.c = null;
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
                voc vocVar = is0Var.r;
                if (z4) {
                    f = 0.0f;
                } else {
                    f = -42.0f;
                }
                vocVar.setTranslationY(pl.M(f));
                sr0 sr0Var = is0Var.n;
                if (z4) {
                    f3 = 42.0f;
                }
                sr0Var.setTranslationY(pl.M(f3));
                return;
            case 7:
                es0 es0Var = (es0) obj;
                ofc ofcVar = es0Var.h;
                wr0 wr0Var = es0Var.f;
                zr0 zr0Var = es0Var.w;
                es0Var.b = false;
                boolean z5 = this.b;
                if (z5) {
                    int i2 = es0Var.e;
                    es0Var.d = i2;
                    es0Var.a0.E = i2;
                    mka.E(i2);
                }
                int b2 = zr0Var.b();
                if (z5) {
                    ofcVar.x1(es0Var.d);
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
                    ofcVar.g1(es0Var.T, (-wr0Var.getPaddingTop()) + es0Var.U);
                }
                super.onAnimationEnd(animator);
                return;
            case 8:
                vx0 vx0Var = (vx0) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                vx0Var.S0 = f3;
                vx0Var.i();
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
                ImageView imageView = ((tf1) obj).d;
                if (!this.b) {
                    i = 8;
                }
                imageView.setVisibility(i);
                return;
            case 13:
                ij1 ij1Var = (ij1) obj;
                if (ij1Var.r != null && (fj1Var = ij1Var.n) != null) {
                    if (this.b) {
                        fj1Var.setVisibility(4);
                    } else {
                        ij1Var.s.setVisibility(4);
                    }
                    ij1Var.r = null;
                    return;
                }
                return;
            case 14:
                cw1 cw1Var = (cw1) obj;
                AnimatorSet animatorSet3 = cw1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        cw1Var.J0.setVisibility(4);
                        return;
                    }
                    if (cw1Var.F0) {
                        view = cw1Var.G0;
                    } else {
                        view = cw1Var.E0;
                    }
                    view.setVisibility(4);
                    return;
                }
                return;
            case 15:
                x22 x22Var = (x22) obj;
                if (x22Var.p2 != null && this.b && x22Var.b2) {
                    l22 l22Var = x22Var.H1;
                    if (l22Var == null || l22Var.X()) {
                        x22Var.B2.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                va2 va2Var = (va2) obj;
                if (va2Var.h != null && (radialProgressView = va2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        va2Var.f.setVisibility(4);
                    }
                    va2Var.h = null;
                    return;
                }
                return;
            case 17:
                ob2 ob2Var = (ob2) obj;
                if (!this.b) {
                    bf0 bf0Var = ob2Var.h;
                    ob2Var.h = ob2Var.n;
                    ob2Var.n = bf0Var;
                    bf0Var.setVisibility(8);
                    ob2Var.n.setAlpha(0.0f);
                    ob2Var.h.setVisibility(0);
                    ob2Var.h.setAlpha(1.0f);
                    return;
                }
                return;
            case 18:
                md2 md2Var = (md2) obj;
                td2 td2Var = md2Var.yb;
                int b3 = td2Var.b();
                int i4 = md2Var.Gb;
                if (i4 != b3) {
                    md2Var.C0(i4, b3, this.b);
                    return;
                }
                md2Var.Jb = false;
                td2Var.b2 = i4;
                return;
            case 19:
                boolean z7 = this.b;
                kf2 kf2Var = (kf2) obj;
                if (animator == kf2Var.e) {
                    if (z7) {
                        f3 = 1.0f;
                    }
                    kf2Var.d = f3;
                    kf2Var.setShown(f3);
                    if (!z7) {
                        kf2Var.setVisibility(8);
                    }
                    kf2Var.a(true);
                    return;
                }
                return;
            case 20:
                fg2 fg2Var = (fg2) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                fg2Var.V1 = f3;
                fg2Var.y1.setTranslationY((-pl.M(7.0f)) * fg2Var.V1);
                return;
            case 21:
                wm2 wm2Var = (wm2) obj;
                uw uwVar = wm2Var.a;
                boolean z8 = this.b;
                if (z8) {
                    f3 = 1.0f;
                }
                wm2Var.d = f3;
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
                zv2 zv2Var = (zv2) obj;
                if (zv2Var.x != null && (radialProgressView3 = zv2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        zv2Var.w.setVisibility(4);
                    }
                    zv2Var.x = null;
                    return;
                }
                return;
            case 25:
                ty2 ty2Var = (ty2) obj;
                AnimatorSet animatorSet4 = ty2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    ty2Var.T = null;
                    if (!this.b) {
                        ty2Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                if (this.b) {
                    ((b63) obj).d(false, false, true, false);
                    return;
                }
                return;
            case 27:
                e73 e73Var = (e73) obj;
                s99 s99Var = e73Var.n;
                e73Var.k();
                e73Var.l();
                boolean z9 = this.b;
                e73Var.a(z9);
                e73Var.m.invalidateOutline();
                if (z9) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                e73Var.j = f2;
                if (z9) {
                    e73Var.k = true;
                    e73Var.a.invalidate();
                }
                s99Var.setCustomEmojiEnterProgress(Utilities.i(e73Var.j, 1.0f, 0.0f));
                if (!z9) {
                    s99Var.setImportantForAccessibility(0);
                    s99Var.setSkipDraw(false);
                    e73Var.f();
                    Runtime.getRuntime().gc();
                    byte b4 = e73Var.z;
                    if (b4 == 4 || b4 == 5) {
                        z = false;
                    }
                    s99Var.setCustomEmojiReactionsBackground(z);
                }
                e73Var.D = false;
                return;
            case 28:
                oi3 oi3Var = (oi3) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                oi3Var.e0 = f3;
                oi3Var.b();
                return;
            default:
                y04 y04Var = (y04) obj;
                b14 b14Var = y04Var.O;
                if (b14Var.U && !y04Var.h) {
                    if (!this.b && !y04Var.n) {
                        y04Var.setBackground(null);
                        return;
                    } else if (y04Var.getBackground() == null) {
                        y04Var.setBackground(wtb.Y(b14Var.k(), 8, 8));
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
                    ((oi3) this.c).performHapticFeedback(3);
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

    public y7(ob2 ob2Var) {
        this.a = (byte) 17;
        this.c = ob2Var;
    }
}
