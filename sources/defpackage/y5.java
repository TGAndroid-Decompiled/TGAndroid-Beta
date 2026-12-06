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

    public y5(icb icbVar, int i, boolean z) {
        this.a = (byte) 5;
        this.d = icbVar;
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
                actionBarLayout.O(true);
                actionBarLayout.o1 = null;
                return;
            case 2:
            default:
                super.onAnimationCancel(animator);
                return;
            case 3:
                b32 b32Var = (b32) obj;
                if (animator.equals(b32Var.V1)) {
                    b32Var.V1 = null;
                    return;
                }
                return;
            case 4:
                AnimatorSet[] animatorSetArr = ((im6) obj).L;
                int i = !this.b ? 1 : 0;
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[i] = null;
                    return;
                }
                return;
            case 5:
                AnimatorSet[] animatorSetArr2 = ((icb) obj).y1;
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
        p22 p22Var;
        byte b = this.a;
        int i = 8;
        float f = 1.0f;
        boolean z = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                tta[] ttaVarArr = aVar.n;
                tta ttaVar = ttaVarArr[1];
                if (ttaVar != null && ttaVar.getParent() != null) {
                    ((ViewGroup) ttaVarArr[1].getParent()).removeView(ttaVarArr[1]);
                }
                ttaVarArr[1] = null;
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
                    actionBarLayout.O(z);
                    actionBarLayout.o1 = null;
                    return;
                }
                return;
            case 2:
                rc0 rc0Var = (rc0) obj;
                rc0Var.H = null;
                boolean z2 = this.b;
                if (!z2) {
                    f = 0.0f;
                }
                rc0Var.n0(false, f);
                if (z) {
                    ic0 ic0Var = rc0Var.a;
                    ic0Var.x = -1.0f;
                    ic0Var.setExpanded(z2);
                    return;
                }
                return;
            case 3:
                boolean z3 = this.b;
                b32 b32Var = (b32) obj;
                if (animator.equals(b32Var.V1)) {
                    if (!z3) {
                        if (!b32Var.O0) {
                            b32Var.M1.setVisibility(4);
                        }
                        b32Var.Q1.setVisibility(4);
                    } else if (b32Var.b2 && ((p22Var = b32Var.H1) == null || p22Var.X())) {
                        b32Var.B2.setVisibility(4);
                    }
                    if (z) {
                        b32Var.w1();
                        u12 u12Var = b32Var.X1;
                        if (z3) {
                            i = 0;
                        }
                        u12Var.setVisibility(i);
                    }
                    b32Var.V1 = null;
                    return;
                }
                return;
            case 4:
                im6 im6Var = (im6) obj;
                AnimatorSet[] animatorSetArr = im6Var.L;
                boolean z4 = this.b;
                AnimatorSet animatorSet = animatorSetArr[!z4 ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator) && !z && z4 && im6Var.N.getAlpha() != 1.0f) {
                    im6Var.N.setAlpha(1.0f);
                    im6Var.N.setScaleX(1.0f);
                    im6Var.N.setScaleY(1.0f);
                    im6Var.N.setVisibility(0);
                    return;
                }
                return;
            default:
                icb icbVar = (icb) obj;
                AnimatorSet[] animatorSetArr2 = icbVar.y1;
                boolean z5 = this.b;
                AnimatorSet animatorSet2 = animatorSetArr2[z5 ? 1 : 0];
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        icbVar.z1[z5 ? 1 : 0].setVisibility(4);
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
