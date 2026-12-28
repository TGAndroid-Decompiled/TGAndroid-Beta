package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zv4 extends AnimatorListenerAdapter {
    public final byte a;
    public final aw4 b;

    public zv4(aw4 aw4Var, byte b) {
        this.a = b;
        this.b = aw4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        aw4 aw4Var = this.b;
        switch (b) {
            case 0:
                int[] iArr = aw4Var.Q;
                aw4Var.P = iArr;
                aw4Var.R = 0.0f;
                aw4Var.c(iArr, 0);
                if (aw4Var.isAttachedToWindow()) {
                    nm.i3(aw4Var.U, 2000L);
                    return;
                }
                return;
            default:
                aw4Var.c0 = 1.0f;
                aw4Var.invalidate();
                return;
        }
    }
}
