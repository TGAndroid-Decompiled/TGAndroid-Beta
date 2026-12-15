package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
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
                ui3 ui3Var = (ui3) obj;
                wi3 wi3Var = ui3Var.n;
                wi3Var.h = null;
                boolean z2 = wi3Var.s;
                vi3[] vi3VarArr = wi3Var.f;
                if (z2) {
                    vi3VarArr[1].setVisibility(8);
                } else {
                    vi3 vi3Var = vi3VarArr[0];
                    vi3VarArr[0] = vi3VarArr[1];
                    vi3VarArr[1] = vi3Var;
                    vi3Var.setVisibility(8);
                    if (wi3Var.f[0].f == wi3Var.e.getFirstTabId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    wi3Var.x = z;
                    wi3Var.e.j(1.0f, wi3Var.f[0].f);
                }
                wi3Var.n = false;
                ui3Var.c = false;
                ui3Var.b = false;
                wi3.d0(wi3Var).setEnabled(true);
                wi3Var.e.setEnabled(true);
                return;
            case 8:
                super.onAnimationEnd(animator);
                ((jj3) obj).P.p = false;
                return;
            case 9:
                ok3 ok3Var = (ok3) obj;
                ok3Var.M.b5(ok3Var.L, 0.0f);
                return;
            case 10:
                nm3 nm3Var = (nm3) obj;
                boolean z3 = nm3Var.H0;
                if (z3) {
                    f = 1.0f;
                }
                nm3Var.I0 = f;
                if (!z3) {
                    nm3Var.F0.setVisibility(8);
                }
                View view2 = nm3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 11:
                nm3 nm3Var2 = ((gm3) obj).f0;
                nm3Var2.i3 = null;
                if (!nm3Var2.m3) {
                    mm3[] mm3VarArr = nm3Var2.f0;
                    mm3 mm3Var = mm3VarArr[0];
                    mm3 mm3Var2 = mm3VarArr[1];
                    mm3VarArr[0] = mm3Var2;
                    mm3VarArr[1] = mm3Var;
                    nm3Var2.A0.j(1.0f, mm3Var2.h);
                    nm3Var2.q5(false);
                    nm3Var2.G5(-1, true);
                    nm3Var2.f0[0].d.getClass();
                    nm3Var2.f0[1].d.getClass();
                }
                nm3Var2.f0[1].setVisibility(8);
                nm3Var2.k5(true);
                nm3Var2.j3 = false;
                nm3Var2.p3 = false;
                nm3.h1(nm3Var2).setEnabled(true);
                nm3Var2.A0.setEnabled(true);
                nm3Var2.M2(nm3Var2.f0[0]);
                return;
            case 12:
                super.onAnimationEnd(animator);
                ((jm3) obj).setScrollEnabled(true);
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
                xp3 xp3Var = (xp3) obj;
                if (xp3Var.G0 <= 0.0f && (yu1Var = xp3Var.F0) != null && xp3Var.H0 == animator) {
                    yu1Var.u0(xp3Var.I0);
                    xp3Var.F0 = null;
                    return;
                }
                return;
            case 16:
                jx3 jx3Var = (jx3) obj;
                jx3Var.O = false;
                jx3Var.d.setTranslationY(0.0f);
                jx3Var.d.setAlpha(0.0f);
                jx3Var.c();
                jx3Var.V = 0.0f;
                jx3Var.k();
                return;
            case 17:
                ((ey3) obj).a.E1 = false;
                return;
            case 18:
                super.onAnimationEnd(animator);
                ((c14) obj).d = null;
                return;
            case 19:
                ((m54) obj).a0 = null;
                return;
            case 20:
                super.onAnimationEnd(animator);
                ((v44) obj).n = null;
                return;
            case 21:
                e64 e64Var = (e64) obj;
                if (e64Var.w == animator) {
                    e64Var.w = null;
                    return;
                }
                return;
            case 22:
                cd4 cd4Var = (cd4) obj;
                if (cd4Var.m0 == animator) {
                    cd4Var.m0 = null;
                    cd4Var.l0 = 1.0f;
                    cd4Var.w0 = false;
                    cd4Var.z0 = false;
                    cd4Var.w();
                    cd4Var.requestLayout();
                    cd4Var.invalidate();
                    return;
                }
                return;
            case 23:
                ((x24) obj).run();
                return;
            case 24:
                sd4 sd4Var = (sd4) ((ld4) obj).d;
                sd4Var.H = -1;
                sd4Var.I = 1.0f;
                while (i < sd4Var.getChildCount()) {
                    sd4Var.getChildAt(i).setAlpha(1.0f);
                    sd4Var.getChildAt(i).setTranslationY(0.0f);
                    i++;
                }
                sd4Var.requestLayout();
                return;
            case 25:
                sd4 sd4Var2 = (sd4) obj;
                sd4Var2.H = -1;
                sd4Var2.I = 1.0f;
                ArrayList arrayList = sd4Var2.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((nd4) obj2).setAlpha(1.0f);
                }
                sd4Var2.requestLayout();
                return;
            case 26:
                xh4 xh4Var = (xh4) obj;
                FrameLayout frameLayout = xh4Var.b;
                n91 n91Var = (n91) xh4Var.c;
                if (n91Var.getParent() != null) {
                    frameLayout.removeView(n91Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) xh4Var.d);
                return;
            case 27:
                ((bk4) obj).a();
                return;
            case 28:
                gr4 gr4Var = (gr4) obj;
                gr4Var.w = 1.0f;
                gr4Var.invalidate();
                return;
            default:
                super.onAnimationEnd(animator);
                ex4 ex4Var = ((zw4) obj).b;
                ex4Var.b.d = 0.0f;
                ex4Var.e0 = null;
                ex4Var.j(ex4Var.M);
                return;
        }
    }
}
