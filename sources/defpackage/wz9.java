package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wz9 extends AnimatorListenerAdapter {
    public final byte a;
    public final c0a b;

    public wz9(c0a c0aVar, byte b) {
        this.a = b;
        this.b = c0aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c0a c0aVar = this.b;
        switch (b) {
            case 0:
                c0aVar.Y = null;
                return;
            case 1:
                c0aVar.V = null;
                return;
            default:
                c0aVar.p0 = null;
                return;
        }
    }
}
