package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x4a extends AnimatorListenerAdapter {
    public final byte a;
    public final z4a b;

    public x4a(z4a z4aVar, byte b) {
        this.a = b;
        this.b = z4aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z4a z4aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                z4aVar.K = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                z4aVar.K = null;
                return;
            default:
                super.onAnimationEnd(animator);
                z4aVar.P = 0.0f;
                z4aVar.K = null;
                z4aVar.O = false;
                z4aVar.d(true, false);
                return;
        }
    }
}
