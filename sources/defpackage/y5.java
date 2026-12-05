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

    public y5(zbb zbbVar, int i, boolean z) {
        this.a = (byte) 5;
        this.d = zbbVar;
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
                w22 w22Var = (w22) obj;
                if (animator.equals(w22Var.V1)) {
                    w22Var.V1 = null;
                    return;
                }
                return;
            case 4:
                AnimatorSet[] animatorSetArr = ((dm6) obj).L;
                int i = !this.b ? 1 : 0;
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[i] = null;
                    return;
                }
                return;
            case 5:
                AnimatorSet[] animatorSetArr2 = ((zbb) obj).y1;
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
        k22 k22Var;
        byte b = this.a;
        int i = 8;
        float f = 1.0f;
        boolean z = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                gta[] gtaVarArr = aVar.n;
                gta gtaVar = gtaVarArr[1];
                if (gtaVar != null && gtaVar.getParent() != null) {
                    ((ViewGroup) gtaVarArr[1].getParent()).removeView(gtaVarArr[1]);
                }
                gtaVarArr[1] = null;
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
                w22 w22Var = (w22) obj;
                if (animator.equals(w22Var.V1)) {
                    if (!z3) {
                        if (!w22Var.O0) {
                            w22Var.M1.setVisibility(4);
                        }
                        w22Var.Q1.setVisibility(4);
                    } else if (w22Var.b2 && ((k22Var = w22Var.H1) == null || k22Var.X())) {
                        w22Var.B2.setVisibility(4);
                    }
                    if (z) {
                        w22Var.w1();
                        p12 p12Var = w22Var.X1;
                        if (z3) {
                            i = 0;
                        }
                        p12Var.setVisibility(i);
                    }
                    w22Var.V1 = null;
                    return;
                }
                return;
            case 4:
                dm6 dm6Var = (dm6) obj;
                AnimatorSet[] animatorSetArr = dm6Var.L;
                boolean z4 = this.b;
                AnimatorSet animatorSet = animatorSetArr[!z4 ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator) && !z && z4 && dm6Var.N.getAlpha() != 1.0f) {
                    dm6Var.N.setAlpha(1.0f);
                    dm6Var.N.setScaleX(1.0f);
                    dm6Var.N.setScaleY(1.0f);
                    dm6Var.N.setVisibility(0);
                    return;
                }
                return;
            default:
                zbb zbbVar = (zbb) obj;
                AnimatorSet[] animatorSetArr2 = zbbVar.y1;
                boolean z5 = this.b;
                AnimatorSet animatorSet2 = animatorSetArr2[z5 ? 1 : 0];
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        zbbVar.z1[z5 ? 1 : 0].setVisibility(4);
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
