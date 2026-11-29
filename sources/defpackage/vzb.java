package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vzb extends AnimatorListenerAdapter {
    public final byte a;
    public final wzb b;

    public vzb(wzb wzbVar, byte b) {
        this.a = b;
        this.b = wzbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wzb wzbVar = this.b;
        switch (b) {
            case 0:
                wzbVar.b.s.setVisibility(8);
                return;
            default:
                wzbVar.b.a.setVisibility(8);
                return;
        }
    }
}
