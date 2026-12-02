package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yo4 extends AnimatorListenerAdapter {
    public final byte a;
    public final cp4 b;

    public yo4(cp4 cp4Var, byte b) {
        this.a = b;
        this.b = cp4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                es7.f(ygc.t0).d(new vl4(this, (byte) 6));
                return;
            default:
                es7.f(ygc.t0).d(new vl4(this, (byte) 7));
                return;
        }
    }
}
