package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x0d extends AnimatorListenerAdapter {
    public final byte a;
    public final z0d b;

    public x0d(z0d z0dVar, byte b) {
        this.a = b;
        this.b = z0dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z0d z0dVar = this.b;
        switch (b) {
            case 0:
                z0dVar.r = 0;
                z0dVar.invalidate();
                return;
            default:
                z0dVar.s = 0;
                z0dVar.invalidate();
                return;
        }
    }
}
