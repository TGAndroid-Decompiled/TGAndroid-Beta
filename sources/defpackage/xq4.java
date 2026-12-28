package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xq4 extends AnimatorListenerAdapter {
    public final byte a;
    public final br4 b;

    public xq4(br4 br4Var, byte b) {
        this.a = b;
        this.b = br4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                yv7.f(b6f.w0).d(new zk4(this, (byte) 12));
                return;
            default:
                yv7.f(b6f.w0).d(new zk4(this, (byte) 13));
                return;
        }
    }
}
