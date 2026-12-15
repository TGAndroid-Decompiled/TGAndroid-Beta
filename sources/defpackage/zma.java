package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class zma extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final qna c;

    public zma(qna qnaVar, boolean z, byte b) {
        this.a = b;
        this.c = qnaVar;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        qna qnaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = qnaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                if (animator.equals(qnaVar.u1)) {
                    qnaVar.u1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        qna qnaVar = this.c;
        switch (b) {
            case 0:
                AnimatorSet[] animatorSetArr = qnaVar.K1;
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        qnaVar.J1[0].setVisibility(4);
                    }
                    animatorSetArr[0] = null;
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = qnaVar.m1;
                if (animator.equals(qnaVar.u1)) {
                    if (!z) {
                        qnaVar.i1.setVisibility(4);
                        FrameLayout frameLayout2 = qnaVar.T1;
                        if (frameLayout2 != null && frameLayout == null) {
                            frameLayout2.setVisibility(4);
                        }
                        qnaVar.l1.setVisibility(4);
                    } else if (frameLayout != null) {
                        frameLayout.setVisibility(4);
                    }
                    qnaVar.u1 = null;
                    return;
                }
                return;
        }
    }
}
