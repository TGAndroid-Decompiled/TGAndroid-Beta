package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xm5 extends AnimatorListenerAdapter {
    public final byte a;
    public final bn5 b;

    public xm5(bn5 bn5Var, byte b) {
        this.a = b;
        this.b = bn5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bn5 bn5Var = this.b;
        switch (b) {
            case 0:
                bn5Var.d = null;
                s45 s45Var = new s45(this, (byte) 22);
                bn5Var.e = s45Var;
                nm.i3(s45Var, bn5Var.w);
                return;
            default:
                bn5Var.setVisibility(4);
                bn5Var.c = null;
                bn5Var.d = null;
                return;
        }
    }
}
