package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class zi2 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public zi2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        a aVar;
        yu1 yu1Var;
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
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
                vn2 vn2Var = (vn2) obj;
                vn2Var.l = 1.0f;
                wn2 wn2Var = vn2Var.p;
                if (wn2Var.n.contains(vn2Var)) {
                    vn2Var.c.K();
                    un2 un2Var = vn2Var.d;
                    if (un2Var != null) {
                        un2Var.pause();
                        vn2Var.d.release(null);
                        vn2Var.d = null;
                    }
                    TextureView textureView = vn2Var.e;
                    if (textureView != null) {
                        bm.E2(textureView);
                        vn2Var.e = null;
                    }
                    vn2Var.f = false;
                    wn2Var.n.remove(vn2Var);
                }
                wn2Var.invalidate();
                return;
            case 2:
                op2 op2Var = (op2) obj;
                op2Var.h = 1.0f;
                op2Var.invalidate();
                return;
            case 3:
                u03 u03Var = (u03) obj;
                u03Var.k = 1.0f;
                u03Var.n = null;
                u03Var.o = null;
                u03Var.p = null;
                View view = u03Var.F;
                if (view != null) {
                    if (u03Var.g == 0 && u03Var.E) {
                        view.setVisibility(8);
                    }
                    u03Var.F.invalidate();
                }
                u03Var.c = -1;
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
                AnimatorSet[] animatorSetArr2 = ((i93) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    return;
                }
                return;
            case 7:
                vi3 vi3Var = (vi3) obj;
                xi3 xi3Var = vi3Var.n;
                xi3Var.h = null;
                boolean z2 = xi3Var.s;
                wi3[] wi3VarArr = xi3Var.f;
                if (z2) {
                    wi3VarArr[1].setVisibility(8);
                } else {
                    wi3 wi3Var = wi3VarArr[0];
                    wi3VarArr[0] = wi3VarArr[1];
                    wi3VarArr[1] = wi3Var;
                    wi3Var.setVisibility(8);
                    if (xi3Var.f[0].f == xi3Var.e.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xi3Var.x = z;
                    xi3Var.e.j(1.0f, xi3Var.f[0].f);
                }
                xi3Var.n = false;
                vi3Var.c = false;
                vi3Var.b = false;
                xi3.d0(xi3Var).setEnabled(true);
                xi3Var.e.setEnabled(true);
                return;
            case 8:
                super.onAnimationEnd(animator);
                ((kj3) obj).P.p = false;
                return;
            case 9:
                pk3 pk3Var = (pk3) obj;
                pk3Var.M.b5(pk3Var.L, 0.0f);
                return;
            case 10:
                om3 om3Var = (om3) obj;
                boolean z3 = om3Var.H0;
                if (z3) {
                    f = 1.0f;
                }
                om3Var.I0 = f;
                if (!z3) {
                    om3Var.F0.setVisibility(8);
                }
                View view2 = om3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 11:
                om3 om3Var2 = ((hm3) obj).f0;
                om3Var2.i3 = null;
                if (!om3Var2.m3) {
                    nm3[] nm3VarArr = om3Var2.f0;
                    nm3 nm3Var = nm3VarArr[0];
                    nm3 nm3Var2 = nm3VarArr[1];
                    nm3VarArr[0] = nm3Var2;
                    nm3VarArr[1] = nm3Var;
                    om3Var2.A0.j(1.0f, nm3Var2.h);
                    om3Var2.q5(false);
                    om3Var2.G5(-1, true);
                    om3Var2.f0[0].d.getClass();
                    om3Var2.f0[1].d.getClass();
                }
                om3Var2.f0[1].setVisibility(8);
                om3Var2.k5(true);
                om3Var2.j3 = false;
                om3Var2.p3 = false;
                aVar = ((e) om3Var2).actionBar;
                aVar.setEnabled(true);
                om3Var2.A0.setEnabled(true);
                om3Var2.M2(om3Var2.f0[0]);
                return;
            case 12:
                super.onAnimationEnd(animator);
                ((km3) obj).setScrollEnabled(true);
                return;
            case 13:
                int i2 = ro3.L;
                ((ro3) ((qo3) obj).b).c();
                return;
            case 14:
                ro3 ro3Var = (ro3) obj;
                ro3Var.d = null;
                ro3Var.e();
                return;
            case 15:
                zp3 zp3Var = (zp3) obj;
                if (zp3Var.G0 <= 0.0f && (yu1Var = zp3Var.F0) != null && zp3Var.H0 == animator) {
                    yu1Var.u0(zp3Var.I0);
                    zp3Var.F0 = null;
                    return;
                }
                return;
            case 16:
                lx3 lx3Var = (lx3) obj;
                lx3Var.O = false;
                lx3Var.d.setTranslationY(0.0f);
                lx3Var.d.setAlpha(0.0f);
                lx3Var.c();
                lx3Var.V = 0.0f;
                lx3Var.k();
                return;
            case 17:
                ((gy3) obj).a.E1 = false;
                return;
            case 18:
                super.onAnimationEnd(animator);
                ((e14) obj).d = null;
                return;
            case 19:
                ((o54) obj).a0 = null;
                return;
            case 20:
                super.onAnimationEnd(animator);
                ((x44) obj).n = null;
                return;
            case 21:
                g64 g64Var = (g64) obj;
                if (g64Var.w == animator) {
                    g64Var.w = null;
                    return;
                }
                return;
            case 22:
                ed4 ed4Var = (ed4) obj;
                if (ed4Var.m0 == animator) {
                    ed4Var.m0 = null;
                    ed4Var.l0 = 1.0f;
                    ed4Var.w0 = false;
                    ed4Var.z0 = false;
                    ed4Var.w();
                    ed4Var.requestLayout();
                    ed4Var.invalidate();
                    return;
                }
                return;
            case 23:
                ((z24) obj).run();
                return;
            case 24:
                ud4 ud4Var = (ud4) ((nd4) obj).d;
                ud4Var.H = -1;
                ud4Var.I = 1.0f;
                while (i < ud4Var.getChildCount()) {
                    ud4Var.getChildAt(i).setAlpha(1.0f);
                    ud4Var.getChildAt(i).setTranslationY(0.0f);
                    i++;
                }
                ud4Var.requestLayout();
                return;
            case 25:
                ud4 ud4Var2 = (ud4) obj;
                ud4Var2.H = -1;
                ud4Var2.I = 1.0f;
                ArrayList arrayList = ud4Var2.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((pd4) obj2).setAlpha(1.0f);
                }
                ud4Var2.requestLayout();
                return;
            case 26:
                zh4 zh4Var = (zh4) obj;
                FrameLayout frameLayout = zh4Var.b;
                n91 n91Var = (n91) zh4Var.c;
                if (n91Var.getParent() != null) {
                    frameLayout.removeView(n91Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) zh4Var.d);
                return;
            case 27:
                ((dk4) obj).a();
                return;
            case 28:
                ir4 ir4Var = (ir4) obj;
                ir4Var.w = 1.0f;
                ir4Var.invalidate();
                return;
            default:
                super.onAnimationEnd(animator);
                gx4 gx4Var = ((bx4) obj).b;
                gx4Var.b.d = 0.0f;
                gx4Var.e0 = null;
                gx4Var.j(gx4Var.M);
                return;
        }
    }
}
