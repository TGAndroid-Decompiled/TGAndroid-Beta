package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yre extends AnimatorListenerAdapter {
    public final byte a;
    public final zre b;

    public yre(zre zreVar, byte b) {
        this.a = b;
        this.b = zreVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zre zreVar = this.b;
        switch (b) {
            case 0:
                zreVar.b.s.setVisibility(8);
                return;
            default:
                zreVar.b.a.setVisibility(8);
                return;
        }
    }
}
