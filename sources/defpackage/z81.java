package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.r;
public final class z81 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public z81(z42 z42Var, ad9 ad9Var) {
        this.a = (byte) 28;
        this.b = z42Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 18:
                ((w62) this.b).a.d0 = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((lb1) obj).x = null;
                return;
            case 2:
                pc1 pc1Var = ((jc1) obj).h0;
                if (pc1Var.g0 == animator) {
                    pc1Var.g0 = null;
                    pc1Var.f.getEditText().setScrollY(pc1Var.c0);
                    return;
                }
                return;
            case 3:
                xg1 xg1Var = (xg1) ((y) obj).b;
                if (animator.equals(xg1Var.S)) {
                    xg1Var.S = null;
                    return;
                }
                return;
            case 4:
                xg1 xg1Var2 = (xg1) obj;
                if (animator.equals(xg1Var2.S)) {
                    xg1Var2.S = null;
                    return;
                }
                return;
            case 5:
                ((uh1) obj).I.setVisibility(8);
                return;
            case 6:
                xi1 xi1Var = (xi1) obj;
                hi1 hi1Var = xi1Var.n0;
                if (hi1Var != null) {
                    if (hi1Var.getParent() != null) {
                        ((ViewGroup) xi1Var.n0.getParent()).removeView(xi1Var.n0);
                    }
                    xi1Var.n0 = null;
                }
                xi1Var.p0 = null;
                super.onAnimationEnd(animator);
                return;
            case 7:
                eq1 eq1Var = (eq1) obj;
                if (eq1Var.a) {
                    eq1Var.d.setTranslationY(0.0f);
                }
                if (eq1Var.b) {
                    eq1Var.e.setTranslationY(0.0f);
                }
                if (eq1Var.f) {
                    eq1Var.h.setTranslationY(0.0f);
                }
                af0 af0Var = eq1Var.c;
                if (af0Var != null) {
                    af0Var.setTranslationY(0.0f);
                }
                eq1Var.n.W2[1] = null;
                return;
            case 8:
                ns1 ns1Var = (ns1) obj;
                ns1Var.setAnimatedTop(0);
                View view = ns1Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    ns1Var.v2.setTranslationY(((1.0f - ns1Var.getTopViewEnterProgress()) * ns1Var.v2.getLayoutParams().height) + ns1Var.I2);
                }
                ns1Var.c8.O9 = null;
                return;
            case 9:
                iu1 iu1Var = (iu1) ((v5) obj).c;
                r rVar = iu1Var.c.R.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    iu1Var.c.R.q3.m();
                    iu1Var.c.R.q3.setVisibility(4);
                    return;
                }
                return;
            case 10:
                iu1 iu1Var2 = (iu1) obj;
                ku1 ku1Var = iu1Var2.c;
                ArrayList arrayList = ku1Var.R.F6;
                ld2 ld2Var = iu1Var2.b;
                arrayList.remove(ld2Var);
                View view2 = ku1Var.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    ku1Var.R.A0.invalidate();
                }
                ld2Var.setAlpha(1.0f);
                ld2Var.getTransitionParams().y0 = false;
                return;
            case 11:
                ((zy1) obj).f.c0.setVisibility(8);
                return;
            case 12:
                ((c02) obj).g0 = 1.0f;
                return;
            case 13:
                ((w22) ((u12) obj).d).A0.setVisibility(8);
                return;
            case 14:
                ((x12) obj).d.B0.setVisibility(8);
                return;
            case 15:
                ((r32) obj).T.setVisibility(8);
                return;
            case 16:
                super.onAnimationEnd(animator);
                c52 c52Var = (c52) obj;
                c52Var.L.setVisibility(8);
                c52Var.d.e.g();
                c52Var.J = (byte) 0;
                q42 q42Var = c52Var.K;
                q42Var.setAlpha(1.0f);
                q42Var.setScaleX(1.0f);
                q42Var.setScaleY(1.0f);
                q42Var.setTranslationX(0.0f);
                q42Var.invalidate();
                return;
            case 17:
                c52 c52Var2 = ((b52) obj).Y;
                if (c52Var2.T.getTag() == null) {
                    c52Var2.T.setVisibility(4);
                }
                c52Var2.U = null;
                return;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((w62) obj).a;
                if (animator.equals(chatAttachAlertPhotoLayout.d0)) {
                    chatAttachAlertPhotoLayout.o0 = true;
                    chatAttachAlertPhotoLayout.d0 = null;
                    return;
                }
                return;
            case 19:
                o72 o72Var = (o72) obj;
                p72 p72Var = o72Var.Q;
                p72Var.V = null;
                p72Var.W = false;
                o72Var.invalidate();
                return;
            case 20:
                m72 m72Var = (m72) obj;
                m72Var.b.R = true;
                m72Var.O.z.invalidate();
                return;
            case 21:
                j92 j92Var = (j92) obj;
                if (j92Var.c0 == animator) {
                    j92Var.c0 = null;
                    j92Var.a0 = false;
                    j92.c0(j92Var);
                    return;
                }
                return;
            case 22:
                ((ha2) obj).w.setVisibility(4);
                return;
            case 23:
                n87 n87Var = (n87) obj;
                n87Var.j = false;
                n87Var.i = false;
                return;
            case 24:
                qe2 qe2Var = (qe2) obj;
                qe2Var.M = 0.0f;
                qe2Var.L = 1.0f;
                wr1 wr1Var = qe2Var.b0;
                if (wr1Var != null) {
                    wr1Var.invalidate();
                }
                qe2Var.U.invalidate();
                ap1 ap1Var = qe2Var.Z;
                if (ap1Var != null) {
                    ap1Var.run();
                    qe2Var.Z = null;
                    return;
                }
                return;
            case 25:
                mf2 mf2Var = (mf2) obj;
                mf2Var.setVisibility(8);
                lf2 lf2Var = mf2Var.b;
                if (lf2Var != null) {
                    mf2Var.removeView(lf2Var);
                    mf2Var.b = null;
                }
                mf2Var.e = null;
                return;
            case 26:
                eg2 eg2Var = (eg2) obj;
                rwb rwbVar = eg2Var.G1;
                if (rwbVar != null) {
                    if (rwbVar.getParent() != null) {
                        ((ViewGroup) eg2Var.G1.getParent()).removeView(eg2Var.G1);
                    }
                    eg2Var.G1 = null;
                }
                eg2Var.I1 = null;
                super.onAnimationEnd(animator);
                return;
            case 27:
                rwb rwbVar2 = (rwb) obj;
                rwbVar2.c = null;
                rwbVar2.a.setShader(null);
                rwbVar2.n = null;
                rwbVar2.r = null;
                rwbVar2.setImageDrawable(null);
                ol.C2(rwbVar2);
                return;
            case 28:
                z42 z42Var = (z42) obj;
                ln4 ln4Var = z42Var.b;
                ln4Var.setAlpha(1.0f);
                ad9.w0(ln4Var);
                ((rh2) z42Var.d).c.removeView(ln4Var);
                return;
            case 29:
                CheckBox checkBox = (CheckBox) obj;
                if (animator.equals(checkBox.s)) {
                    checkBox.s = null;
                }
                if (!checkBox.y) {
                    checkBox.H = null;
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                j91 j91Var = (j91) this.b;
                for (int i = 0; i < j91Var.b.getChildCount(); i++) {
                    int i2 = j91Var.Q;
                    int i3 = j91Var.R;
                    int i4 = g91.E;
                    ((g91) j91Var.b.getChildAt(i)).c(i2, i3);
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public z81(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
