package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class z7b extends AnimatorListenerAdapter {
    public final byte a;
    public final a8b b;

    public z7b(a8b a8bVar, byte b) {
        this.a = b;
        this.b = a8bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a8b a8bVar = this.b;
        switch (b) {
            case 0:
                a8bVar.s.setVisibility(8);
                return;
            case 1:
                a8bVar.s.setVisibility(8);
                return;
            default:
                a8bVar.s.setVisibility(8);
                return;
        }
    }
}
