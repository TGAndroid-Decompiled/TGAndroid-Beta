package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class z0e extends AnimatorListenerAdapter {
    public final byte a;
    public final d1e b;

    public z0e(d1e d1eVar, byte b) {
        this.a = b;
        this.b = d1eVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d1e d1eVar = this.b;
        switch (b) {
            case 0:
                d1eVar.w = 0;
                d1eVar.n.setVisibility(8);
                return;
            case 1:
                d1eVar.w = 0;
                return;
            default:
                d1eVar.J.setVisibility(8);
                return;
        }
    }
}
