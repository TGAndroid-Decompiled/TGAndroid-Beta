package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x3f extends AnimatorListenerAdapter {
    public final byte a;
    public final a4f b;

    public x3f(a4f a4fVar, byte b) {
        this.a = b;
        this.b = a4fVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a4f a4fVar = this.b;
        switch (b) {
            case 0:
                a4fVar.w = 0;
                a4fVar.n.setVisibility(8);
                return;
            case 1:
                a4fVar.w = 0;
                return;
            default:
                a4fVar.J.setVisibility(8);
                return;
        }
    }
}
