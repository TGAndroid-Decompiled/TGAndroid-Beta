package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class z7a extends AnimatorListenerAdapter {
    public final byte a;
    public final f8a b;

    public z7a(f8a f8aVar, byte b) {
        this.a = b;
        this.b = f8aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f8a f8aVar = this.b;
        switch (b) {
            case 0:
                f8aVar.b0 = null;
                return;
            case 1:
                f8aVar.Y = null;
                return;
            default:
                f8aVar.s0 = null;
                return;
        }
    }
}
