package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x0e extends AnimatorListenerAdapter {
    public final byte a;
    public final y0e b;

    public x0e(y0e y0eVar, byte b) {
        this.a = b;
        this.b = y0eVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y0e y0eVar = this.b;
        switch (b) {
            case 0:
                y0eVar.b.s.setVisibility(8);
                return;
            default:
                y0eVar.b.a.setVisibility(8);
                return;
        }
    }
}
