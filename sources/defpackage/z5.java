package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
public final class z5 extends AnimatorListenerAdapter {
    public final byte a;
    public boolean b;
    public final boolean c;
    public final Object d;

    public z5(l7b l7bVar, int i, boolean z) {
        this.a = (byte) 5;
        this.d = l7bVar;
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
                actionBarLayout.n1 = false;
                actionBarLayout.s.setAlpha(1.0f);
                actionBarLayout.O(true);
                actionBarLayout.r1 = null;
                return;
            case 2:
            default:
                super.onAnimationCancel(animator);
                return;
            case 3:
                s12 s12Var = (s12) obj;
                if (animator.equals(s12Var.Y1)) {
                    s12Var.Y1 = null;
                    return;
                }
                return;
            case 4:
                AnimatorSet[] animatorSetArr = ((tl6) obj).O;
                int i = !this.b ? 1 : 0;
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[i] = null;
                    return;
                }
                return;
            case 5:
                AnimatorSet[] animatorSetArr2 = ((l7b) obj).B1;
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
        g12 g12Var;
        byte b = this.a;
        int i = 8;
        float f = 1.0f;
        boolean z = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                kpa[] kpaVarArr = aVar.n;
                kpa kpaVar = kpaVarArr[1];
                if (kpaVar != null && kpaVar.getParent() != null) {
                    ((ViewGroup) kpaVarArr[1].getParent()).removeView(kpaVarArr[1]);
                }
                kpaVarArr[1] = null;
                aVar.B0 = false;
                if (this.b && z) {
                    aVar.r.setVisibility(8);
                }
                aVar.requestLayout();
                return;
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                if (!this.b) {
                    actionBarLayout.n1 = false;
                    actionBarLayout.s.setAlpha(1.0f);
                    actionBarLayout.O(z);
                    actionBarLayout.r1 = null;
                    return;
                }
                return;
            case 2:
                ld0 ld0Var = (ld0) obj;
                ld0Var.K = null;
                boolean z2 = this.b;
                if (!z2) {
                    f = 0.0f;
                }
                ld0Var.w0(false, f);
                if (z) {
                    cd0 cd0Var = ld0Var.a;
                    cd0Var.x = -1.0f;
                    cd0Var.setExpanded(z2);
                    return;
                }
                return;
            case 3:
                boolean z3 = this.b;
                s12 s12Var = (s12) obj;
                if (animator.equals(s12Var.Y1)) {
                    if (!z3) {
                        if (!s12Var.R0) {
                            s12Var.P1.setVisibility(4);
                        }
                        s12Var.T1.setVisibility(4);
                    } else if (s12Var.e2 && ((g12Var = s12Var.K1) == null || g12Var.X())) {
                        s12Var.E2.setVisibility(4);
                    }
                    if (z) {
                        s12Var.w1();
                        o02 o02Var = s12Var.a2;
                        if (z3) {
                            i = 0;
                        }
                        o02Var.setVisibility(i);
                    }
                    s12Var.Y1 = null;
                    return;
                }
                return;
            case 4:
                tl6 tl6Var = (tl6) obj;
                AnimatorSet[] animatorSetArr = tl6Var.O;
                boolean z4 = this.b;
                AnimatorSet animatorSet = animatorSetArr[!z4 ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator) && !z && z4 && tl6Var.Q.getAlpha() != 1.0f) {
                    tl6Var.Q.setAlpha(1.0f);
                    tl6Var.Q.setScaleX(1.0f);
                    tl6Var.Q.setScaleY(1.0f);
                    tl6Var.Q.setVisibility(0);
                    return;
                }
                return;
            default:
                l7b l7bVar = (l7b) obj;
                AnimatorSet[] animatorSetArr2 = l7bVar.B1;
                boolean z5 = this.b;
                AnimatorSet animatorSet2 = animatorSetArr2[z5 ? 1 : 0];
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        l7bVar.C1[z5 ? 1 : 0].setVisibility(4);
                    }
                    animatorSetArr2[z5 ? 1 : 0] = null;
                    return;
                }
                return;
        }
    }

    public z5(ActionBarLayout actionBarLayout, boolean z) {
        this.a = (byte) 1;
        this.d = actionBarLayout;
        this.c = z;
    }

    public z5(Object obj, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = z2;
    }
}
