package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class wla extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final nma c;

    public wla(nma nmaVar, boolean z, byte b) {
        this.a = b;
        this.c = nmaVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        nma nmaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = nmaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                if (animator.equals(nmaVar.u1)) {
                    nmaVar.u1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        nma nmaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = nmaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        nmaVar.J1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = nmaVar.m1;
                if (animator.equals(nmaVar.u1)) {
                    if (!z) {
                        nmaVar.i1.setVisibility(4);
                        FrameLayout frameLayout2 = nmaVar.T1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        nmaVar.l1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    nmaVar.u1 = null;
                    return;
                }
                return;
        }
    }
}
