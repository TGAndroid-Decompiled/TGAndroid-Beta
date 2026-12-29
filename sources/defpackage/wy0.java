package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;
public final class wy0 extends AnimatorListenerAdapter {
    public final byte a;
    public final dz0 b;

    public wy0(dz0 dz0Var, byte b) {
        this.a = b;
        this.b = dz0Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        dz0 dz0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = dz0Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    dz0Var.B0 = null;
                    dz0Var.C0 = (byte) 0;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = dz0Var.B0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    dz0Var.B0 = null;
                    dz0Var.C0 = (byte) 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dz0 dz0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = dz0Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    dz0Var.B0 = null;
                    dz0Var.C0 = (byte) 0;
                    dz0Var.j0();
                    yy0 yy0Var = dz0Var.A0;
                    if (yy0Var != null) {
                        yy0Var.a();
                    }
                    if (dz0Var.M) {
                        dz0Var.c.setLayerType(0, null);
                    }
                    if (dz0Var.Y) {
                        WindowManager.LayoutParams attributes = dz0Var.getWindow().getAttributes();
                        attributes.flags &= -1025;
                        dz0Var.getWindow().setAttributes(attributes);
                    }
                }
                if (dz0Var.M0) {
                    ex7.e().k(102, 512);
                }
                dz0Var.N0.e();
                return;
            default:
                AnimatorSet animatorSet2 = dz0Var.B0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    dz0Var.B0 = null;
                    dz0Var.C0 = (byte) 0;
                    nm.h3(new nt0(this, (byte) 9));
                }
                ex7.e().k(102, 512);
                return;
        }
    }
}
