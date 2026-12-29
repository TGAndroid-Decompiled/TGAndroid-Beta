package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x0a extends AnimatorListenerAdapter {
    public final byte a;
    public final d1a b;

    public x0a(d1a d1aVar, byte b) {
        this.a = b;
        this.b = d1aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d1a d1aVar = this.b;
        switch (b) {
            case 0:
                d1aVar.b0 = null;
                return;
            case 1:
                d1aVar.Y = null;
                return;
            default:
                d1aVar.s0 = null;
                return;
        }
    }
}
