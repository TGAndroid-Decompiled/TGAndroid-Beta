package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zj8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ak8 b;

    public zj8(ak8 ak8Var, byte b) {
        this.a = b;
        this.b = ak8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ak8 ak8Var = this.b;
        switch (b) {
            case 0:
                ak8Var.a.n.setVisibility(8);
                return;
            default:
                ak8Var.a.h.setVisibility(8);
                return;
        }
    }
}
