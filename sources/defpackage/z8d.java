package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class z8d extends AnimatorListenerAdapter {
    public final byte a;
    public final b9d b;

    public z8d(b9d b9dVar, byte b) {
        this.a = b;
        this.b = b9dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b9d b9dVar = this.b;
        switch (b) {
            case 0:
                b9dVar.r = 0;
                b9dVar.invalidate();
                return;
            default:
                b9dVar.s = 0;
                b9dVar.invalidate();
                return;
        }
    }
}
