package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yf8 extends AnimatorListenerAdapter {
    public final byte a;
    public final zf8 b;

    public yf8(zf8 zf8Var, byte b) {
        this.a = b;
        this.b = zf8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zf8 zf8Var = this.b;
        switch (b) {
            case 0:
                zf8Var.a.n.setVisibility(8);
                return;
            default:
                zf8Var.a.h.setVisibility(8);
                return;
        }
    }
}
