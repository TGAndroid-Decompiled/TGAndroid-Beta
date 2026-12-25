package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class xi2 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public xi2(b72 b72Var, go9 go9Var) {
        this.a = (byte) 1;
        this.b = b72Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        nw1 nw1Var;
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                eac eacVar = (eac) obj;
                eacVar.c = null;
                eacVar.a.setShader(null);
                eacVar.n = null;
                eacVar.r = null;
                eacVar.setImageDrawable(null);
                cn.F2(eacVar);
                return;
            case 1:
                b72 b72Var = (b72) obj;
                nt4 nt4Var = b72Var.b;
                nt4Var.setAlpha(1.0f);
                go9.w0(nt4Var);
                ((ok2) b72Var.d).c.removeView(nt4Var);
                return;
            case 2:
                CheckBox checkBox = (CheckBox) obj;
                if (animator.equals(checkBox.s)) {
                    checkBox.s = null;
                }
                if (!checkBox.y) {
                    checkBox.K = null;
                    return;
                }
                return;
            case 3:
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                if (animator.equals(checkBoxBase.p)) {
                    checkBoxBase.p = null;
                }
                if (!checkBoxBase.q) {
                    checkBoxBase.E = null;
                    return;
                }
                return;
            case 4:
                yp2 yp2Var = (yp2) obj;
                yp2Var.l = 1.0f;
                zp2 zp2Var = yp2Var.p;
                if (zp2Var.n.contains(yp2Var)) {
                    yp2Var.c.J();
                    xp2 xp2Var = yp2Var.d;
                    if (xp2Var != null) {
                        xp2Var.pause();
                        yp2Var.d.release(null);
                        yp2Var.d = null;
                    }
                    TextureView textureView = yp2Var.e;
                    if (textureView != null) {
                        cn.F2(textureView);
                        yp2Var.e = null;
                    }
                    yp2Var.f = false;
                    zp2Var.n.remove(yp2Var);
                }
                zp2Var.invalidate();
                return;
            case 5:
                tr2 tr2Var = (tr2) obj;
                tr2Var.h = 1.0f;
                tr2Var.invalidate();
                return;
            case 6:
                z23 z23Var = (z23) obj;
                z23Var.k = 1.0f;
                z23Var.n = null;
                z23Var.o = null;
                z23Var.p = null;
                View view = z23Var.F;
                if (view != null) {
                    if (z23Var.g == 0 && z23Var.E) {
                        view.setVisibility(8);
                    }
                    z23Var.F.invalidate();
                }
                z23Var.c = -1;
                return;
            case 7:
                ((CropAreaView) obj).g0 = null;
                return;
            case 8:
                AnimatorSet[] animatorSetArr = (AnimatorSet[]) obj;
                if (animator.equals(animatorSetArr[0])) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            case 9:
                AnimatorSet[] animatorSetArr2 = ((qb3) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    return;
                }
                return;
            case 10:
                lm3 lm3Var = (lm3) obj;
                nm3 nm3Var = lm3Var.n;
                nm3Var.h = null;
                boolean z2 = nm3Var.s;
                mm3[] mm3VarArr = nm3Var.f;
                if (z2) {
                    mm3VarArr[1].setVisibility(8);
                } else {
                    mm3 mm3Var = mm3VarArr[0];
                    mm3VarArr[0] = mm3VarArr[1];
                    mm3VarArr[1] = mm3Var;
                    mm3Var.setVisibility(8);
                    if (nm3Var.f[0].f == nm3Var.e.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    nm3Var.x = z;
                    nm3Var.e.j(1.0f, nm3Var.f[0].f);
                }
                nm3Var.n = false;
                lm3Var.c = false;
                lm3Var.b = false;
                nm3.j0(nm3Var).setEnabled(true);
                nm3Var.e.setEnabled(true);
                return;
            case 11:
                super.onAnimationEnd(animator);
                ((bn3) obj).S.p = false;
                return;
            case 12:
                fo3 fo3Var = (fo3) obj;
                fo3Var.M.i5(fo3Var.L, 0.0f);
                return;
            case 13:
                eq3 eq3Var = (eq3) obj;
                boolean z3 = eq3Var.K0;
                if (z3) {
                    f = 1.0f;
                }
                eq3Var.L0 = f;
                if (!z3) {
                    eq3Var.I0.setVisibility(8);
                }
                View view2 = eq3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 14:
                eq3 eq3Var2 = ((xp3) obj).i0;
                eq3Var2.l3 = null;
                if (!eq3Var2.p3) {
                    dq3[] dq3VarArr = eq3Var2.i0;
                    dq3 dq3Var = dq3VarArr[0];
                    dq3 dq3Var2 = dq3VarArr[1];
                    dq3VarArr[0] = dq3Var2;
                    dq3VarArr[1] = dq3Var;
                    eq3Var2.D0.j(1.0f, dq3Var2.h);
                    eq3Var2.x5(false);
                    eq3Var2.N5(-1, true);
                    eq3Var2.i0[0].d.getClass();
                    eq3Var2.i0[1].d.getClass();
                }
                eq3Var2.i0[1].setVisibility(8);
                eq3Var2.r5(true);
                eq3Var2.m3 = false;
                eq3Var2.s3 = false;
                eq3.o1(eq3Var2).setEnabled(true);
                eq3Var2.D0.setEnabled(true);
                eq3Var2.T2(eq3Var2.i0[0]);
                return;
            case 15:
                super.onAnimationEnd(animator);
                ((aq3) obj).setScrollEnabled(true);
                return;
            case 16:
                int i2 = is3.O;
                ((is3) ((hs3) obj).b).c();
                return;
            case 17:
                is3 is3Var = (is3) obj;
                is3Var.d = null;
                is3Var.e();
                return;
            case 18:
                st3 st3Var = (st3) obj;
                if (st3Var.J0 <= 0.0f && (nw1Var = st3Var.I0) != null && st3Var.K0 == animator) {
                    nw1Var.v0(st3Var.L0);
                    st3Var.I0 = null;
                    return;
                }
                return;
            case 19:
                e14 e14Var = (e14) obj;
                e14Var.R = false;
                e14Var.d.setTranslationY(0.0f);
                e14Var.d.setAlpha(0.0f);
                e14Var.c();
                e14Var.b0 = 0.0f;
                e14Var.k();
                return;
            case 20:
                ((i24) obj).a.H1 = false;
                return;
            case 21:
                super.onAnimationEnd(animator);
                ((f54) obj).b = null;
                return;
            case 22:
                ((n94) obj).d0 = null;
                return;
            case 23:
                super.onAnimationEnd(animator);
                ((w84) obj).h = null;
                return;
            case 24:
                fa4 fa4Var = (fa4) obj;
                if (fa4Var.w == animator) {
                    fa4Var.w = null;
                    return;
                }
                return;
            case 25:
                vh4 vh4Var = (vh4) obj;
                if (vh4Var.q0 == animator) {
                    vh4Var.q0 = null;
                    vh4Var.p0 = 1.0f;
                    vh4Var.A0 = false;
                    vh4Var.D0 = false;
                    vh4Var.w();
                    vh4Var.requestLayout();
                    vh4Var.invalidate();
                    return;
                }
                return;
            case 26:
                ((h34) obj).run();
                return;
            case 27:
                ki4 ki4Var = (ki4) ((di4) obj).d;
                ki4Var.K = -1;
                ki4Var.L = 1.0f;
                while (i < ki4Var.getChildCount()) {
                    ki4Var.getChildAt(i).setAlpha(1.0f);
                    ki4Var.getChildAt(i).setTranslationY(0.0f);
                    i++;
                }
                ki4Var.requestLayout();
                return;
            case 28:
                ki4 ki4Var2 = (ki4) obj;
                ki4Var2.K = -1;
                ki4Var2.L = 1.0f;
                ArrayList arrayList = ki4Var2.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((fi4) obj2).setAlpha(1.0f);
                }
                ki4Var2.requestLayout();
                return;
            default:
                rm4 rm4Var = (rm4) obj;
                FrameLayout frameLayout = rm4Var.b;
                cb1 cb1Var = (cb1) rm4Var.c;
                if (cb1Var.getParent() != null) {
                    frameLayout.removeView(cb1Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) rm4Var.d);
                return;
        }
    }

    public xi2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
