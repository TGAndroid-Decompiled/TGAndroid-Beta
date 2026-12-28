package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yab extends AnimatorListenerAdapter {
    public final byte a;
    public final zab b;

    public yab(zab zabVar, byte b) {
        this.a = b;
        this.b = zabVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zab zabVar = this.b;
        switch (b) {
            case 0:
                zabVar.s.setVisibility(8);
                return;
            case 1:
                zabVar.s.setVisibility(8);
                return;
            default:
                zabVar.s.setVisibility(8);
                return;
        }
    }
}
