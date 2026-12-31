package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class z19 extends AnimatorListenerAdapter {
    public final byte a;
    public final a29 b;

    public z19(a29 a29Var, byte b) {
        this.a = b;
        this.b = a29Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        a29 a29Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = a29Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    a29Var.s = null;
                    a29Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = a29Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    a29Var.s = null;
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a29 a29Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = a29Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    a29Var.h = null;
                }
                ws7.e().k(102, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = a29Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    a29Var.s = null;
                    if (a29Var.x) {
                        a29Var.setLayerType(0, null);
                    }
                }
                ws7.e().k(102, 512);
                return;
            default:
                AnimatorSet animatorSet3 = a29Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    a29Var.s = null;
                    pm.h3(new nv8(this, (byte) 10));
                }
                ws7.e().k(102, 512);
                return;
        }
    }
}
