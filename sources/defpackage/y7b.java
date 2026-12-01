package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class y7b extends AnimatorListenerAdapter {
    public final byte a;
    public final z7b b;

    public y7b(z7b z7bVar, byte b) {
        this.a = b;
        this.b = z7bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z7b z7bVar = this.b;
        switch (b) {
            case 0:
                z7bVar.s.setVisibility(8);
                return;
            case 1:
                z7bVar.s.setVisibility(8);
                return;
            default:
                z7bVar.s.setVisibility(8);
                return;
        }
    }
}
