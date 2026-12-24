package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class y9c extends AnimatorListenerAdapter {
    public final byte a;
    public final cac b;

    public y9c(cac cacVar, byte b) {
        this.a = b;
        this.b = cacVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cac cacVar = this.b;
        switch (b) {
            case 0:
                cacVar.w = 0;
                cacVar.n.setVisibility(8);
                return;
            case 1:
                cacVar.w = 0;
                return;
            default:
                cacVar.G.setVisibility(8);
                return;
        }
    }
}
