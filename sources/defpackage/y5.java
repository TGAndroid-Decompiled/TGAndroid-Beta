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

    public y5(nab nabVar, int i, boolean z) {
        this.a = (byte) 5;
        this.d = nabVar;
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
                x22 x22Var = (x22) obj;
                if (animator.equals(x22Var.V1)) {
                    x22Var.V1 = null;
                    return;
                }
                return;
            case 4:
                AnimatorSet[] animatorSetArr = ((tl6) obj).L;
                int i = !this.b ? 1 : 0;
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[i] = null;
                    return;
                }
                return;
            case 5:
                AnimatorSet[] animatorSetArr2 = ((nab) obj).y1;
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
        l22 l22Var;
        byte b = this.a;
        int i = 8;
        float f = 1.0f;
        boolean z = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                ura[] uraVarArr = aVar.n;
                ura uraVar = uraVarArr[1];
                if (uraVar != null && uraVar.getParent() != null) {
                    ((ViewGroup) uraVarArr[1].getParent()).removeView(uraVarArr[1]);
                }
                uraVarArr[1] = null;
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
                mc0 mc0Var = (mc0) obj;
                mc0Var.H = null;
                boolean z2 = this.b;
                if (!z2) {
                    f = 0.0f;
                }
                mc0Var.n0(false, f);
                if (z) {
                    dc0 dc0Var = mc0Var.a;
                    dc0Var.x = -1.0f;
                    dc0Var.setExpanded(z2);
                    return;
                }
                return;
            case 3:
                boolean z3 = this.b;
                x22 x22Var = (x22) obj;
                if (animator.equals(x22Var.V1)) {
                    if (!z3) {
                        if (!x22Var.O0) {
                            x22Var.M1.setVisibility(4);
                        }
                        x22Var.Q1.setVisibility(4);
                    } else if (x22Var.b2 && ((l22Var = x22Var.H1) == null || l22Var.X())) {
                        x22Var.B2.setVisibility(4);
                    }
                    if (z) {
                        x22Var.w1();
                        q12 q12Var = x22Var.X1;
                        if (z3) {
                            i = 0;
                        }
                        q12Var.setVisibility(i);
                    }
                    x22Var.V1 = null;
                    return;
                }
                return;
            case 4:
                tl6 tl6Var = (tl6) obj;
                AnimatorSet[] animatorSetArr = tl6Var.L;
                boolean z4 = this.b;
                AnimatorSet animatorSet = animatorSetArr[!z4 ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator) && !z && z4 && tl6Var.N.getAlpha() != 1.0f) {
                    tl6Var.N.setAlpha(1.0f);
                    tl6Var.N.setScaleX(1.0f);
                    tl6Var.N.setScaleY(1.0f);
                    tl6Var.N.setVisibility(0);
                    return;
                }
                return;
            default:
                nab nabVar = (nab) obj;
                AnimatorSet[] animatorSetArr2 = nabVar.y1;
                boolean z5 = this.b;
                AnimatorSet animatorSet2 = animatorSetArr2[z5 ? 1 : 0];
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        nabVar.z1[z5 ? 1 : 0].setVisibility(4);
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
