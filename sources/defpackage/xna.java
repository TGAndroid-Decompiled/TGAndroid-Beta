package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class xna extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final noa c;

    public xna(noa noaVar, boolean z, byte b) {
        this.a = b;
        this.c = noaVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        noa noaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = noaVar.N1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                if (animator.equals(noaVar.x1)) {
                    noaVar.x1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        noa noaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = noaVar.N1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        noaVar.M1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = noaVar.p1;
                if (animator.equals(noaVar.x1)) {
                    if (!z) {
                        noaVar.l1.setVisibility(4);
                        FrameLayout frameLayout2 = noaVar.W1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        noaVar.o1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    noaVar.x1 = null;
                    return;
                }
                return;
        }
    }
}
