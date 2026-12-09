package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zbb extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final bcb c;

    public zbb(bcb bcbVar, boolean z, byte b) {
        this.a = b;
        this.c = bcbVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bcb bcbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    bcbVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    bcbVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        bcb bcbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    bcbVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    bcbVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
