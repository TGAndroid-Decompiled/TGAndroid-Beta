package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vz5 extends AnimatorListenerAdapter {
    public final byte a;
    public final wz5 b;

    public vz5(wz5 wz5Var, byte b) {
        this.a = b;
        this.b = wz5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wz5 wz5Var = this.b;
        switch (b) {
            case 0:
                wz5Var.e.T1 = null;
                wz5Var.requestLayout();
                return;
            default:
                wz5Var.e.T1 = null;
                wz5Var.a = false;
                return;
        }
    }
}
