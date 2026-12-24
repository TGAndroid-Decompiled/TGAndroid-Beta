package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class z8a extends AnimatorListenerAdapter {
    public final byte a;
    public final f9a b;

    public z8a(f9a f9aVar, byte b) {
        this.a = b;
        this.b = f9aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f9a f9aVar = this.b;
        switch (b) {
            case 0:
                f9aVar.b0 = null;
                return;
            case 1:
                f9aVar.Y = null;
                return;
            default:
                f9aVar.s0 = null;
                return;
        }
    }
}
