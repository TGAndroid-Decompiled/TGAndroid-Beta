package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;
public final class wz0 extends AnimatorListenerAdapter {
    public final byte a;
    public final d01 b;

    public wz0(d01 d01Var, byte b) {
        this.a = b;
        this.b = d01Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        d01 d01Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = d01Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    d01Var.B0 = null;
                    d01Var.C0 = (byte) 0;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = d01Var.B0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    d01Var.B0 = null;
                    d01Var.C0 = (byte) 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d01 d01Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = d01Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    d01Var.B0 = null;
                    d01Var.C0 = (byte) 0;
                    d01Var.j0();
                    yz0 yz0Var = d01Var.A0;
                    if (yz0Var != null) {
                        yz0Var.a();
                    }
                    if (d01Var.M) {
                        d01Var.c.setLayerType(0, null);
                    }
                    if (d01Var.Y) {
                        WindowManager.LayoutParams attributes = d01Var.getWindow().getAttributes();
                        attributes.flags &= -1025;
                        d01Var.getWindow().setAttributes(attributes);
                    }
                }
                if (d01Var.M0) {
                    e38.e().k(102, 512);
                }
                d01Var.N0.e();
                return;
            default:
                AnimatorSet animatorSet2 = d01Var.B0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    d01Var.B0 = null;
                    d01Var.C0 = (byte) 0;
                    an.h3(new lu0(this, (byte) 9));
                }
                e38.e().k(102, 512);
                return;
        }
    }
}
