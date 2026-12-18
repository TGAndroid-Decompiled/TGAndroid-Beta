package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wt4 extends AnimatorListenerAdapter {
    public final byte a;
    public final au4 b;

    public wt4(au4 au4Var, byte b) {
        this.a = b;
        this.b = au4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                v18.f(ztc.w0).d(new cp4(this, (byte) 7));
                return;
            default:
                v18.f(ztc.w0).d(new cp4(this, (byte) 8));
                return;
        }
    }
}
