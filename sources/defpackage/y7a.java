package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class y7a extends AnimatorListenerAdapter {
    public final byte a;
    public final a8a b;

    public y7a(a8a a8aVar, byte b) {
        this.a = b;
        this.b = a8aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a8a a8aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                a8aVar.J = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                a8aVar.J = null;
                return;
            default:
                super.onAnimationEnd(animator);
                a8aVar.O = 0.0f;
                a8aVar.J = null;
                a8aVar.N = false;
                a8aVar.d(true, false);
                return;
        }
    }
}
