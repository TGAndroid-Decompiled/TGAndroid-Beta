package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xz9 extends AnimatorListenerAdapter {
    public final byte a;
    public final d0a b;

    public xz9(d0a d0aVar, byte b) {
        this.a = b;
        this.b = d0aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d0a d0aVar = this.b;
        switch (b) {
            case 0:
                d0aVar.Y = null;
                return;
            case 1:
                d0aVar.V = null;
                return;
            default:
                d0aVar.p0 = null;
                return;
        }
    }
}
