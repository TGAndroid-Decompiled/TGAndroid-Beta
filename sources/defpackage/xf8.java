package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xf8 extends AnimatorListenerAdapter {
    public final byte a;
    public final zf8 b;

    public xf8(zf8 zf8Var, byte b) {
        this.a = b;
        this.b = zf8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zf8 zf8Var = this.b;
        switch (b) {
            case 0:
                zf8Var.v1 = null;
                return;
            default:
                zf8Var.w1 = null;
                return;
        }
    }
}
