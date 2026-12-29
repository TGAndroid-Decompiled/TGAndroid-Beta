package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yq4 extends AnimatorListenerAdapter {
    public final byte a;
    public final cr4 b;

    public yq4(cr4 cr4Var, byte b) {
        this.a = b;
        this.b = cr4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                ex7.f(t9f.w0).d(new al4(this, (byte) 12));
                return;
            default:
                ex7.f(t9f.w0).d(new al4(this, (byte) 13));
                return;
        }
    }
}
