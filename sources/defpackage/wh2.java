package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class wh2 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public wh2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        ru1 ru1Var;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                if (animator.equals(checkBoxBase.p)) {
                    checkBoxBase.p = null;
                }
                if (!checkBoxBase.q) {
                    checkBoxBase.C = null;
                    return;
                }
                return;
            case 1:
                qm2 qm2Var = (qm2) obj;
                qm2Var.l = 1.0f;
                rm2 rm2Var = qm2Var.p;
                if (rm2Var.n.contains(qm2Var)) {
                    qm2Var.c.K();
                    pm2 pm2Var = qm2Var.d;
                    if (pm2Var != null) {
                        pm2Var.pause();
                        qm2Var.d.release(null);
                        qm2Var.d = null;
                    }
                    TextureView textureView = qm2Var.e;
                    if (textureView != null) {
                        hm.B2(textureView);
                        qm2Var.e = null;
                    }
                    qm2Var.f = false;
                    rm2Var.n.remove(qm2Var);
                }
                rm2Var.invalidate();
                return;
            case 2:
                jo2 jo2Var = (jo2) obj;
                jo2Var.h = 1.0f;
                jo2Var.invalidate();
                return;
            case 3:
                jz2 jz2Var = (jz2) obj;
                jz2Var.l = 1.0f;
                jz2Var.o = null;
                jz2Var.p = null;
                jz2Var.q = null;
                View view = jz2Var.G;
                if (view != null) {
                    if (jz2Var.h == 0 && jz2Var.F) {
                        view.setVisibility(8);
                    }
                    jz2Var.G.invalidate();
                }
                jz2Var.c = -1;
                return;
            case 4:
                ((CropAreaView) obj).d0 = null;
                return;
            case 5:
                AnimatorSet[] animatorSetArr = (AnimatorSet[]) obj;
                if (animator.equals(animatorSetArr[0])) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            case 6:
                AnimatorSet[] animatorSetArr2 = ((v73) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    return;
                }
                return;
            case 7:
                ih3 ih3Var = (ih3) obj;
                kh3 kh3Var = ih3Var.n;
                kh3Var.h = null;
                boolean z2 = kh3Var.s;
                jh3[] jh3VarArr = kh3Var.f;
                if (z2) {
                    jh3VarArr[1].setVisibility(8);
                } else {
                    jh3 jh3Var = jh3VarArr[0];
                    jh3VarArr[0] = jh3VarArr[1];
                    jh3VarArr[1] = jh3Var;
                    jh3Var.setVisibility(8);
                    if (kh3Var.f[0].f == kh3Var.e.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    kh3Var.x = z;
                    kh3Var.e.i(1.0f, kh3Var.f[0].f);
                }
                kh3Var.n = false;
                ih3Var.c = false;
                ih3Var.b = false;
                kh3.c0(kh3Var).setEnabled(true);
                kh3Var.e.setEnabled(true);
                return;
            case 8:
                super.onAnimationEnd(animator);
                ((xh3) obj).P.p = false;
                return;
            case 9:
                bj3 bj3Var = (bj3) obj;
                bj3Var.M.a5(bj3Var.L, 0.0f);
                return;
            case 10:
                bl3 bl3Var = (bl3) obj;
                boolean z3 = bl3Var.H0;
                if (z3) {
                    f = 1.0f;
                }
                bl3Var.I0 = f;
                if (!z3) {
                    bl3Var.F0.setVisibility(8);
                }
                View view2 = bl3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 11:
                bl3 bl3Var2 = ((uk3) obj).u0;
                bl3Var2.i3 = null;
                if (!bl3Var2.m3) {
                    al3[] al3VarArr = bl3Var2.f0;
                    al3 al3Var = al3VarArr[0];
                    al3 al3Var2 = al3VarArr[1];
                    al3VarArr[0] = al3Var2;
                    al3VarArr[1] = al3Var;
                    bl3Var2.A0.j(1.0f, al3Var2.h);
                    bl3Var2.p5(false);
                    bl3Var2.F5(-1, true);
                    bl3Var2.f0[0].d.getClass();
                    bl3Var2.f0[1].d.getClass();
                }
                bl3Var2.f0[1].setVisibility(8);
                bl3Var2.j5(true);
                bl3Var2.j3 = false;
                bl3Var2.p3 = false;
                bl3.i1(bl3Var2).setEnabled(true);
                bl3Var2.A0.setEnabled(true);
                bl3Var2.M2(bl3Var2.f0[0]);
                return;
            case 12:
                super.onAnimationEnd(animator);
                ((xk3) obj).setScrollEnabled(true);
                return;
            case 13:
                int i = gn3.L;
                ((gn3) ((fn3) obj).b).c();
                return;
            case 14:
                gn3 gn3Var = (gn3) obj;
                gn3Var.d = null;
                gn3Var.e();
                return;
            case 15:
                io3 io3Var = (io3) obj;
                if (io3Var.G0 <= 0.0f && (ru1Var = io3Var.F0) != null && io3Var.H0 == animator) {
                    ru1Var.s0(io3Var.I0);
                    io3Var.F0 = null;
                    return;
                }
                return;
            case 16:
                qv3 qv3Var = (qv3) obj;
                qv3Var.P = false;
                qv3Var.d.setTranslationY(0.0f);
                qv3Var.d.setAlpha(0.0f);
                qv3Var.c(0.0f);
                qv3Var.S = 0.0f;
                qv3Var.j();
                return;
            case 17:
                ((kw3) obj).a.I1 = false;
                return;
            case 18:
                super.onAnimationEnd(animator);
                ((jz3) obj).d = null;
                return;
            case 19:
                ((t34) obj).a0 = null;
                return;
            case 20:
                super.onAnimationEnd(animator);
                ((c34) obj).n = null;
                return;
            case 21:
                l44 l44Var = (l44) obj;
                if (l44Var.w == animator) {
                    l44Var.w = null;
                    return;
                }
                return;
            case 22:
                df4 df4Var = (df4) obj;
                FrameLayout frameLayout = df4Var.b;
                b91 b91Var = (b91) df4Var.c;
                if (b91Var.getParent() != null) {
                    frameLayout.removeView(b91Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((gb) df4Var.d);
                return;
            case 23:
                ((ih4) obj).a();
                return;
            case 24:
                oo4 oo4Var = (oo4) obj;
                oo4Var.w = 1.0f;
                oo4Var.invalidate();
                return;
            case 25:
                super.onAnimationEnd(animator);
                ku4 ku4Var = ((fu4) obj).b;
                ku4Var.b.d = 0.0f;
                ku4Var.e0 = null;
                ku4Var.j(ku4Var.M);
                return;
            case 26:
                cv4 cv4Var = (cv4) ((cn0) obj).c;
                cv4Var.G.setVisibility(8);
                cv4Var.d.setVisibility(8);
                return;
            case 27:
                ((xx4) obj).b.v1.setVisibility(8);
                return;
            case 28:
                db5 db5Var = ((ga5) obj).o;
                db5 db5Var2 = db5.s5;
                db5Var.S0();
                db5Var.b.invalidate();
                db5Var.J1.invalidate();
                if (db5Var.l2) {
                    db5Var.l2 = false;
                    db5Var.E0(true);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                ta5 ta5Var = (ta5) obj;
                ta5Var.G = null;
                db5 db5Var3 = ta5Var.L;
                db5Var3.J1.invalidate();
                db5Var3.T3.invalidate();
                db5Var3.b.invalidate();
                db5Var3.G1();
                ta5Var.H.clear();
                ta5Var.I.clear();
                return;
        }
    }
}
