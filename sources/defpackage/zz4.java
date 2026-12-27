package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zz4 extends AnimatorListenerAdapter {
    public final byte a;
    public final a05 b;

    public zz4(a05 a05Var, byte b) {
        this.a = b;
        this.b = a05Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a05 a05Var = this.b;
        switch (b) {
            case 0:
                int[] iArr = a05Var.Q;
                a05Var.P = iArr;
                a05Var.R = 0.0f;
                a05Var.c(iArr, 0);
                if (a05Var.isAttachedToWindow()) {
                    an.i3(a05Var.U, 2000L);
                    return;
                }
                return;
            default:
                a05Var.c0 = 1.0f;
                a05Var.invalidate();
                return;
        }
    }
}
