package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class z0d extends AnimatorListenerAdapter {
    public final byte a;
    public final a1d b;

    public z0d(a1d a1dVar, byte b) {
        this.a = b;
        this.b = a1dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a1d a1dVar = this.b;
        switch (b) {
            case 0:
                a1dVar.E = null;
                return;
            default:
                a1dVar.E = null;
                return;
        }
    }
}
