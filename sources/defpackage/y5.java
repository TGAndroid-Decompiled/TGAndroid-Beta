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

    public y5(fdb fdbVar, int i, boolean z) {
        this.a = (byte) 5;
        this.d = fdbVar;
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
                f32 f32Var = (f32) obj;
                if (animator.equals(f32Var.V1)) {
                    f32Var.V1 = null;
                    return;
                }
                return;
            case 4:
                AnimatorSet[] animatorSetArr = ((nn6) obj).L;
                int i = !this.b ? 1 : 0;
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[i] = null;
                    return;
                }
                return;
            case 5:
                AnimatorSet[] animatorSetArr2 = ((fdb) obj).y1;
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
        t22 t22Var;
        byte b = this.a;
        int i = 8;
        float f = 1.0f;
        boolean z = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                qua[] quaVarArr = aVar.n;
                qua quaVar = quaVarArr[1];
                if (quaVar != null && quaVar.getParent() != null) {
                    ((ViewGroup) quaVarArr[1].getParent()).removeView(quaVarArr[1]);
                }
                quaVarArr[1] = null;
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
                wc0 wc0Var = (wc0) obj;
                wc0Var.H = null;
                boolean z2 = this.b;
                if (!z2) {
                    f = 0.0f;
                }
                wc0Var.n0(false, f);
                if (z) {
                    nc0 nc0Var = wc0Var.a;
                    nc0Var.x = -1.0f;
                    nc0Var.setExpanded(z2);
                    return;
                }
                return;
            case 3:
                boolean z3 = this.b;
                f32 f32Var = (f32) obj;
                if (animator.equals(f32Var.V1)) {
                    if (!z3) {
                        if (!f32Var.O0) {
                            f32Var.M1.setVisibility(4);
                        }
                        f32Var.Q1.setVisibility(4);
                    } else if (f32Var.b2 && ((t22Var = f32Var.H1) == null || t22Var.X())) {
                        f32Var.B2.setVisibility(4);
                    }
                    if (z) {
                        f32Var.w1();
                        y12 y12Var = f32Var.X1;
                        if (z3) {
                            i = 0;
                        }
                        y12Var.setVisibility(i);
                    }
                    f32Var.V1 = null;
                    return;
                }
                return;
            case 4:
                nn6 nn6Var = (nn6) obj;
                AnimatorSet[] animatorSetArr = nn6Var.L;
                boolean z4 = this.b;
                AnimatorSet animatorSet = animatorSetArr[!z4 ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator) && !z && z4 && nn6Var.N.getAlpha() != 1.0f) {
                    nn6Var.N.setAlpha(1.0f);
                    nn6Var.N.setScaleX(1.0f);
                    nn6Var.N.setScaleY(1.0f);
                    nn6Var.N.setVisibility(0);
                    return;
                }
                return;
            default:
                fdb fdbVar = (fdb) obj;
                AnimatorSet[] animatorSetArr2 = fdbVar.y1;
                boolean z5 = this.b;
                AnimatorSet animatorSet2 = animatorSetArr2[z5 ? 1 : 0];
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        fdbVar.z1[z5 ? 1 : 0].setVisibility(4);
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
