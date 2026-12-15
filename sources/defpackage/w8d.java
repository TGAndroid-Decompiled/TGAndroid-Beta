package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class w8d extends AnimatorListenerAdapter {
    public final byte a;
    public final x8d b;

    public w8d(x8d x8dVar, byte b) {
        this.a = b;
        this.b = x8dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x8d x8dVar = this.b;
        switch (b) {
            case 0:
                x8dVar.E = null;
                return;
            default:
                x8dVar.E = null;
                return;
        }
    }
}
