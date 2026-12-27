package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xmb extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final zmb c;

    public xmb(zmb zmbVar, boolean z, byte b) {
        this.a = b;
        this.c = zmbVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zmb zmbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    zmbVar.h.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    zmbVar.y.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        zmb zmbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    zmbVar.h.setVisibility(0);
                    return;
                }
                return;
            default:
                if (z) {
                    zmbVar.y.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
