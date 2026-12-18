package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class z7d extends AnimatorListenerAdapter {
    public final byte a;
    public final b8d b;

    public z7d(b8d b8dVar, byte b) {
        this.a = b;
        this.b = b8dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b8d b8dVar = this.b;
        switch (b) {
            case 0:
                b8dVar.r = 0;
                b8dVar.invalidate();
                return;
            default:
                b8dVar.s = 0;
                b8dVar.invalidate();
                return;
        }
    }
}
