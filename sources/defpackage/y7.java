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
                ((m92) obj).h = null;
                return;
            case 17:
                this.b = true;
                return;
            case 23:
                ((go2) obj).y = null;
                return;
            case 24:
                ((lu2) obj).x = null;
                return;
            case 25:
                ex2 ex2Var = (ex2) obj;
                AnimatorSet animatorSet4 = ex2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    ex2Var.T = null;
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
                a8Var.setTextColor(en2.f(f3, -1, -9194260));
                a8Var.setIconColor(en2.f(f3, -1, -9194260));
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
                ((c20) obj).a[this.b ? 1 : 0].setVisibility(8);
                return;
            case 4:
                dc0 dc0Var = (dc0) obj;
                if (!this.b) {
                    dc0Var.setVisibility(4);
                    si4 si4Var = ((tb0) dc0Var).H;
                    if (si4Var.a) {
                        si4Var.a = false;
                        if (((tb0) si4Var.d).getParent() != null) {
                            ((WindowManager) si4Var.c).removeView((tb0) si4Var.d);
                        }
                        tb0 tb0Var = (tb0) si4Var.d;
                        tb0Var.F = true;
                        ac0 ac0Var = tb0Var.E;
                        if (ac0Var != null) {
                            if (ac0Var.g) {
                                ac0Var.g = false;
                                ac0Var.b.n(ac0Var.a, ac0Var.e);
                            }
                            tb0Var.E = null;
                        }
                        si4Var.d = null;
                        ((ViewGroup) si4Var.b).requestDisallowInterceptTouchEvent(false);
                        si4Var.b = null;
                        si4Var.c = null;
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
                llc llcVar = kr0Var.r;
                if (z4) {
                    f = 0.0f;
                } else {
                    f = -42.0f;
                }
                llcVar.setTranslationY(gl.M(f));
                uq0 uq0Var = kr0Var.n;
                if (z4) {
                    f3 = 42.0f;
                }
                uq0Var.setTranslationY(gl.M(f3));
                return;
            case 7:
                gr0 gr0Var = (gr0) obj;
                fcc fccVar = gr0Var.h;
                yq0 yq0Var = gr0Var.f;
                br0 br0Var = gr0Var.w;
                gr0Var.b = false;
                boolean z5 = this.b;
                if (z5) {
                    int i2 = gr0Var.e;
                    gr0Var.d = i2;
                    gr0Var.a0.E = i2;
                    kha.E(i2);
                }
                int b2 = br0Var.b();
                if (z5) {
                    fccVar.x1(gr0Var.d);
                    yq0Var.c0();
                    if (br0Var.b() == b2) {
                        gl.W3(yq0Var);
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
                    fccVar.g1(gr0Var.T, (-yq0Var.getPaddingTop()) + gr0Var.U);
                }
                super.onAnimationEnd(animator);
                return;
            case 8:
                xw0 xw0Var = (xw0) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                xw0Var.S0 = f3;
                xw0Var.h();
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
                m92 m92Var = (m92) obj;
                if (m92Var.h != null && (radialProgressView = m92Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        m92Var.f.setVisibility(4);
                    }
                    m92Var.h = null;
                    return;
                }
                return;
            case 17:
                fa2 fa2Var = (fa2) obj;
                if (!this.b) {
                    de0 de0Var = fa2Var.h;
                    fa2Var.h = fa2Var.n;
                    fa2Var.n = de0Var;
                    de0Var.setVisibility(8);
                    fa2Var.n.setAlpha(0.0f);
                    fa2Var.h.setVisibility(0);
                    fa2Var.h.setAlpha(1.0f);
                    return;
                }
                return;
            case 18:
                ec2 ec2Var = (ec2) obj;
                lc2 lc2Var = ec2Var.vb;
                int b3 = lc2Var.b();
                int i4 = ec2Var.Db;
                if (i4 != b3) {
                    ec2Var.C0(i4, b3, this.b);
                    return;
                }
                ec2Var.Gb = false;
                lc2Var.b2 = i4;
                return;
            case 19:
                boolean z7 = this.b;
                be2 be2Var = (be2) obj;
                if (animator == be2Var.e) {
                    if (z7) {
                        f3 = 1.0f;
                    }
                    be2Var.d = f3;
                    be2Var.setShown(f3);
                    if (!z7) {
                        be2Var.setVisibility(8);
                    }
                    be2Var.a(true);
                    return;
                }
                return;
            case 20:
                xe2 xe2Var = (xe2) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                xe2Var.Z1 = f3;
                xe2Var.C1.setTranslationY((-gl.M(7.0f)) * xe2Var.Z1);
                return;
            case 21:
                nl2 nl2Var = (nl2) obj;
                hw hwVar = nl2Var.a;
                boolean z8 = this.b;
                if (z8) {
                    f3 = 1.0f;
                }
                nl2Var.d = f3;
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
                go2 go2Var = (go2) obj;
                if (go2Var.y != null && (radialProgressView2 = go2Var.E) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        go2Var.w.setVisibility(4);
                    }
                    go2Var.y = null;
                    return;
                }
                return;
            case 24:
                lu2 lu2Var = (lu2) obj;
                if (lu2Var.x != null && (radialProgressView3 = lu2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        lu2Var.w.setVisibility(4);
                    }
                    lu2Var.x = null;
                    return;
                }
                return;
            case 25:
                ex2 ex2Var = (ex2) obj;
                AnimatorSet animatorSet4 = ex2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    ex2Var.T = null;
                    if (!this.b) {
                        ex2Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                if (this.b) {
                    ((k43) obj).d(false, false, true, false);
                    return;
                }
                return;
            case 27:
                n53 n53Var = (n53) obj;
                q69 q69Var = n53Var.n;
                n53Var.k();
                n53Var.l();
                boolean z9 = this.b;
                n53Var.a(z9);
                n53Var.m.invalidateOutline();
                if (z9) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                n53Var.j = f2;
                if (z9) {
                    n53Var.k = true;
                    n53Var.a.invalidate();
                }
                q69Var.setCustomEmojiEnterProgress(Utilities.i(n53Var.j, 1.0f, 0.0f));
                if (!z9) {
                    q69Var.setImportantForAccessibility(0);
                    q69Var.setSkipDraw(false);
                    n53Var.f();
                    Runtime.getRuntime().gc();
                    byte b4 = n53Var.z;
                    if (b4 == 4 || b4 == 5) {
                        z = false;
                    }
                    q69Var.setCustomEmojiReactionsBackground(z);
                }
                n53Var.D = false;
                return;
            case 28:
                yg3 yg3Var = (yg3) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                yg3Var.e0 = f3;
                yg3Var.b();
                return;
            default:
                dz3 dz3Var = (dz3) obj;
                gz3 gz3Var = dz3Var.O;
                if (gz3Var.U && !dz3Var.h) {
                    if (!this.b && !dz3Var.n) {
                        dz3Var.setBackground(null);
                        return;
                    } else if (dz3Var.getBackground() == null) {
                        dz3Var.setBackground(pqb.Y(gz3Var.k(), 8, 8));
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
                    ((yg3) this.c).performHapticFeedback(3);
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

    public y7(fa2 fa2Var) {
        this.a = (byte) 17;
        this.c = fa2Var;
    }
}
