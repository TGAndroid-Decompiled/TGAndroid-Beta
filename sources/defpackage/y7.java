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
                AnimatorSet[] animatorSetArr = ((id) obj).G;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    return;
                }
                return;
            case 5:
                sk0 sk0Var = (sk0) obj;
                AnimatorSet animatorSet2 = sk0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    sk0Var.h = null;
                    return;
                }
                return;
            case 13:
                ((ii1) obj).r = null;
                return;
            case 14:
                cv1 cv1Var = (cv1) obj;
                AnimatorSet animatorSet3 = cv1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    cv1Var.W0 = null;
                    return;
                }
                return;
            case 15:
                ((s12) obj).V2 = null;
                return;
            case 16:
                ((n92) obj).h = null;
                return;
            case 17:
                this.b = true;
                return;
            case 23:
                ((ho2) obj).y = null;
                return;
            case 24:
                ((mu2) obj).x = null;
                return;
            case 25:
                gx2 gx2Var = (gx2) obj;
                AnimatorSet animatorSet4 = gx2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    gx2Var.T = null;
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
        fi1 fi1Var;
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
                a8Var.setTextColor(fn2.f(f3, -1, -9194260));
                a8Var.setIconColor(fn2.f(f3, -1, -9194260));
                return;
            case 1:
                AnimatorSet[] animatorSetArr = ((id) obj).G;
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
                oVar.r0.setTranslationY(((1.0f - f3) * hl.M(51.0f)) + oVar.q0);
                if (!z3) {
                    oVar.r0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                ((c20) obj).a[this.b ? 1 : 0].setVisibility(8);
                return;
            case 4:
                dc0 dc0Var = (dc0) obj;
                if (!this.b) {
                    dc0Var.setVisibility(4);
                    zi4 zi4Var = ((tb0) dc0Var).H;
                    if (zi4Var.a) {
                        zi4Var.a = false;
                        if (((tb0) zi4Var.d).getParent() != null) {
                            ((WindowManager) zi4Var.c).removeView((tb0) zi4Var.d);
                        }
                        tb0 tb0Var = (tb0) zi4Var.d;
                        tb0Var.F = true;
                        ac0 ac0Var = tb0Var.E;
                        if (ac0Var != null) {
                            if (ac0Var.g) {
                                ac0Var.g = false;
                                ac0Var.b.n(ac0Var.a, ac0Var.e);
                            }
                            tb0Var.E = null;
                        }
                        zi4Var.d = null;
                        ((ViewGroup) zi4Var.b).requestDisallowInterceptTouchEvent(false);
                        zi4Var.b = null;
                        zi4Var.c = null;
                        return;
                    }
                    return;
                }
                return;
            case 5:
                sk0 sk0Var = (sk0) obj;
                AnimatorSet animatorSet2 = sk0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        sk0Var.c.setVisibility(4);
                        return;
                    } else {
                        sk0Var.b.setVisibility(4);
                        return;
                    }
                }
                return;
            case 6:
                kr0 kr0Var = (kr0) obj;
                boolean z4 = this.b;
                if (!z4) {
                    f4 = 0.0f;
                }
                kr0Var.x = f4;
                tmc tmcVar = kr0Var.r;
                if (z4) {
                    f = 0.0f;
                } else {
                    f = -42.0f;
                }
                tmcVar.setTranslationY(hl.M(f));
                uq0 uq0Var = kr0Var.n;
                if (z4) {
                    f3 = 42.0f;
                }
                uq0Var.setTranslationY(hl.M(f3));
                return;
            case 7:
                gr0 gr0Var = (gr0) obj;
                mdc mdcVar = gr0Var.h;
                yq0 yq0Var = gr0Var.f;
                br0 br0Var = gr0Var.w;
                gr0Var.b = false;
                boolean z5 = this.b;
                if (z5) {
                    int i2 = gr0Var.e;
                    gr0Var.d = i2;
                    gr0Var.a0.E = i2;
                    qia.E(i2);
                }
                int b2 = br0Var.b();
                if (z5) {
                    mdcVar.x1(gr0Var.d);
                    yq0Var.c0();
                    if (br0Var.b() == b2) {
                        hl.W3(yq0Var);
                    } else {
                        br0Var.f();
                    }
                }
                gr0Var.r.setVisibility(8);
                int i3 = gr0Var.T;
                if (i3 >= 0) {
                    if (z5 && (m = gr0Var.s.m(i3)) != null) {
                        gr0Var.U = m.getTop();
                    }
                    mdcVar.g1(gr0Var.T, (-yq0Var.getPaddingTop()) + gr0Var.U);
                }
                super.onAnimationEnd(animator);
                return;
            case 8:
                xw0 xw0Var = (xw0) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                xw0Var.S0 = f3;
                xw0Var.i();
                return;
            case 9:
                w41 w41Var = (w41) obj;
                if (animator == w41Var.g) {
                    w41Var.g = null;
                    if (this.b) {
                        f3 = 1.0f;
                    }
                    w41Var.j = f3;
                    w41Var.b();
                    return;
                }
                return;
            case 10:
                d51 d51Var = (d51) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                d51Var.Q = f3;
                d51Var.invalidate();
                return;
            case 11:
                sb1 sb1Var = (sb1) obj;
                boolean z6 = this.b;
                if (!z6) {
                    sb1Var.r.setVisibility(8);
                    ob1 ob1Var = sb1Var.N;
                    if (ob1Var != null) {
                        ob1Var.setVisibility(8);
                    }
                }
                if (z6) {
                    sb1Var.f.getEditText().setAllowDrawCursor(true);
                }
                sb1Var.c(z6);
                return;
            case 12:
                ImageView imageView = ((te1) obj).d;
                if (!this.b) {
                    i = 8;
                }
                imageView.setVisibility(i);
                return;
            case 13:
                ii1 ii1Var = (ii1) obj;
                if (ii1Var.r != null && (fi1Var = ii1Var.n) != null) {
                    if (this.b) {
                        fi1Var.setVisibility(4);
                    } else {
                        ii1Var.s.setVisibility(4);
                    }
                    ii1Var.r = null;
                    return;
                }
                return;
            case 14:
                cv1 cv1Var = (cv1) obj;
                AnimatorSet animatorSet3 = cv1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        cv1Var.J0.setVisibility(4);
                        return;
                    }
                    if (cv1Var.F0) {
                        view = cv1Var.G0;
                    } else {
                        view = cv1Var.E0;
                    }
                    view.setVisibility(4);
                    return;
                }
                return;
            case 15:
                s12 s12Var = (s12) obj;
                if (s12Var.V2 != null) {
                    if (this.b) {
                        if (s12Var.P2) {
                            k12 k12Var = s12Var.v2;
                            if (k12Var == null || k12Var.M()) {
                                s12Var.u3.setVisibility(4);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    r7 r7Var = s12Var.b3;
                    if (r7Var != null) {
                        r7Var.setVisibility(4);
                    }
                    if (s12Var.N2 != 0 || !s12Var.n3) {
                        s12Var.X2.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                n92 n92Var = (n92) obj;
                if (n92Var.h != null && (radialProgressView = n92Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        n92Var.f.setVisibility(4);
                    }
                    n92Var.h = null;
                    return;
                }
                return;
            case 17:
                ga2 ga2Var = (ga2) obj;
                if (!this.b) {
                    de0 de0Var = ga2Var.h;
                    ga2Var.h = ga2Var.n;
                    ga2Var.n = de0Var;
                    de0Var.setVisibility(8);
                    ga2Var.n.setAlpha(0.0f);
                    ga2Var.h.setVisibility(0);
                    ga2Var.h.setAlpha(1.0f);
                    return;
                }
                return;
            case 18:
                fc2 fc2Var = (fc2) obj;
                mc2 mc2Var = fc2Var.vb;
                int b3 = mc2Var.b();
                int i4 = fc2Var.Db;
                if (i4 != b3) {
                    fc2Var.C0(i4, b3, this.b);
                    return;
                }
                fc2Var.Gb = false;
                mc2Var.b2 = i4;
                return;
            case 19:
                boolean z7 = this.b;
                ce2 ce2Var = (ce2) obj;
                if (animator == ce2Var.e) {
                    if (z7) {
                        f3 = 1.0f;
                    }
                    ce2Var.d = f3;
                    ce2Var.setShown(f3);
                    if (!z7) {
                        ce2Var.setVisibility(8);
                    }
                    ce2Var.a(true);
                    return;
                }
                return;
            case 20:
                ye2 ye2Var = (ye2) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                ye2Var.Z1 = f3;
                ye2Var.C1.setTranslationY((-hl.M(7.0f)) * ye2Var.Z1);
                return;
            case 21:
                ol2 ol2Var = (ol2) obj;
                hw hwVar = ol2Var.a;
                boolean z8 = this.b;
                if (z8) {
                    f3 = 1.0f;
                }
                ol2Var.d = f3;
                hwVar.invalidate();
                if (!z8) {
                    i = 8;
                }
                hwVar.setVisibility(i);
                return;
            case 22:
                if (!this.b) {
                    ((p) obj).I.setVisibility(8);
                    return;
                }
                return;
            case 23:
                ho2 ho2Var = (ho2) obj;
                if (ho2Var.y != null && (radialProgressView2 = ho2Var.E) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        ho2Var.w.setVisibility(4);
                    }
                    ho2Var.y = null;
                    return;
                }
                return;
            case 24:
                mu2 mu2Var = (mu2) obj;
                if (mu2Var.x != null && (radialProgressView3 = mu2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        mu2Var.w.setVisibility(4);
                    }
                    mu2Var.x = null;
                    return;
                }
                return;
            case 25:
                gx2 gx2Var = (gx2) obj;
                AnimatorSet animatorSet4 = gx2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    gx2Var.T = null;
                    if (!this.b) {
                        gx2Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                if (this.b) {
                    ((m43) obj).d(false, false, true, false);
                    return;
                }
                return;
            case 27:
                p53 p53Var = (p53) obj;
                w79 w79Var = p53Var.n;
                p53Var.k();
                p53Var.l();
                boolean z9 = this.b;
                p53Var.a(z9);
                p53Var.m.invalidateOutline();
                if (z9) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                p53Var.j = f2;
                if (z9) {
                    p53Var.k = true;
                    p53Var.a.invalidate();
                }
                w79Var.setCustomEmojiEnterProgress(Utilities.i(p53Var.j, 1.0f, 0.0f));
                if (!z9) {
                    w79Var.setImportantForAccessibility(0);
                    w79Var.setSkipDraw(false);
                    p53Var.f();
                    Runtime.getRuntime().gc();
                    byte b4 = p53Var.z;
                    if (b4 == 4 || b4 == 5) {
                        z = false;
                    }
                    w79Var.setCustomEmojiReactionsBackground(z);
                }
                p53Var.D = false;
                return;
            case 28:
                bh3 bh3Var = (bh3) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                bh3Var.e0 = f3;
                bh3Var.b();
                return;
            default:
                gz3 gz3Var = (gz3) obj;
                jz3 jz3Var = gz3Var.O;
                if (jz3Var.U && !gz3Var.h) {
                    if (!this.b && !gz3Var.n) {
                        gz3Var.setBackground(null);
                        return;
                    } else if (gz3Var.getBackground() == null) {
                        gz3Var.setBackground(xrb.Y(jz3Var.k(), 8, 8));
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
                    ((bh3) this.c).performHapticFeedback(3);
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

    public y7(ga2 ga2Var) {
        this.a = (byte) 17;
        this.c = ga2Var;
    }
}
