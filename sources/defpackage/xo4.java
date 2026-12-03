package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xo4 extends AnimatorListenerAdapter {
    public final byte a;
    public final bp4 b;

    public xo4(bp4 bp4Var, byte b) {
        this.a = b;
        this.b = bp4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                ds7.f(xgc.t0).d(new ul4(this, (byte) 6));
                return;
            default:
                ds7.f(xgc.t0).d(new ul4(this, (byte) 7));
                return;
        }
    }
}
