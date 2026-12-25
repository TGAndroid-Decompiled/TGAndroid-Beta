package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zu4 extends AnimatorListenerAdapter {
    public final byte a;
    public final dv4 b;

    public zu4(dv4 dv4Var, byte b) {
        this.a = b;
        this.b = dv4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                v28.f(yuc.w0).d(new yo4(this, (byte) 12));
                return;
            default:
                v28.f(yuc.w0).d(new yo4(this, (byte) 13));
                return;
        }
    }
}
