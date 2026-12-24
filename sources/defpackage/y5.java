package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
public final class y5 extends AnimatorListenerAdapter {
    public final byte a;
    public boolean b;
    public final boolean c;
    public final Object d;

    public y5(ngb ngbVar, int i, boolean z) {
        this.a = (byte) 5;
        this.d = ngbVar;
        this.b = i;
        this.c = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 1:
                this.b = true;
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                actionBarLayout.k1 = false;
                actionBarLayout.s.setAlpha(1.0f);
                actionBarLayout.N(true);
                actionBarLayout.o1 = null;
                return;
            case 2:
            default:
                super.onAnimationCancel(animator);
                return;
            case 3:
                u22 u22Var = (u22) obj;
                if (animator.equals(u22Var.V1)) {
                    u22Var.V1 = null;
                    return;
                }
                return;
            case 4:
                AnimatorSet[] animatorSetArr = ((cp6) obj).L;
                int i = !this.b ? 1 : 0;
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[i] = null;
                    return;
                }
                return;
            case 5:
                AnimatorSet[] animatorSetArr2 = ((ngb) obj).y1;
                boolean z = this.b;
                AnimatorSet animatorSet2 = animatorSetArr2[z ? 1 : 0];
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    animatorSetArr2[z ? 1 : 0] = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        i22 i22Var;
        byte b = this.a;
        int i = 8;
        float f = 1.0f;
        boolean z = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                xxa[] xxaVarArr = aVar.n;
                xxa xxaVar = xxaVarArr[1];
                if (xxaVar != null && xxaVar.getParent() != null) {
                    ((ViewGroup) xxaVarArr[1].getParent()).removeView(xxaVarArr[1]);
                }
                xxaVarArr[1] = null;
                aVar.y0 = false;
                if (this.b && z) {
                    aVar.r.setVisibility(8);
                }
                aVar.requestLayout();
                return;
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                if (!this.b) {
                    actionBarLayout.k1 = false;
                    actionBarLayout.s.setAlpha(1.0f);
                    actionBarLayout.N(z);
                    actionBarLayout.o1 = null;
                    return;
                }
                return;
            case 2:
                xc0 xc0Var = (xc0) obj;
                xc0Var.H = null;
                boolean z2 = this.b;
                if (!z2) {
                    f = 0.0f;
                }
                xc0Var.q0(false, f);
                if (z) {
                    oc0 oc0Var = xc0Var.a;
                    oc0Var.x = -1.0f;
                    oc0Var.setExpanded(z2);
                    return;
                }
                return;
            case 3:
                boolean z3 = this.b;
                u22 u22Var = (u22) obj;
                if (animator.equals(u22Var.V1)) {
                    if (!z3) {
                        if (!u22Var.O0) {
                            u22Var.M1.setVisibility(4);
                        }
                        u22Var.Q1.setVisibility(4);
                    } else if (u22Var.b2 && ((i22Var = u22Var.H1) == null || i22Var.X())) {
                        u22Var.B2.setVisibility(4);
                    }
                    if (z) {
                        u22Var.w1();
                        n12 n12Var = u22Var.X1;
                        if (z3) {
                            i = 0;
                        }
                        n12Var.setVisibility(i);
                    }
                    u22Var.V1 = null;
                    return;
                }
                return;
            case 4:
                cp6 cp6Var = (cp6) obj;
                AnimatorSet[] animatorSetArr = cp6Var.L;
                boolean z4 = this.b;
                AnimatorSet animatorSet = animatorSetArr[!z4 ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator) && !z && z4 && cp6Var.N.getAlpha() != 1.0f) {
                    cp6Var.N.setAlpha(1.0f);
                    cp6Var.N.setScaleX(1.0f);
                    cp6Var.N.setScaleY(1.0f);
                    cp6Var.N.setVisibility(0);
                    return;
                }
                return;
            default:
                ngb ngbVar = (ngb) obj;
                AnimatorSet[] animatorSetArr2 = ngbVar.y1;
                boolean z5 = this.b;
                AnimatorSet animatorSet2 = animatorSetArr2[z5 ? 1 : 0];
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        ngbVar.z1[z5 ? 1 : 0].setVisibility(4);
                    }
                    animatorSetArr2[z5 ? 1 : 0] = null;
                    return;
                }
                return;
        }
    }

    public y5(ActionBarLayout actionBarLayout, boolean z) {
        this.a = (byte) 1;
        this.d = actionBarLayout;
        this.c = z;
    }

    public y5(Object obj, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = z2;
    }
}
