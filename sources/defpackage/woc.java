package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class woc extends AnimatorListenerAdapter {
    public final byte a;
    public final xoc b;

    public woc(xoc xocVar, byte b) {
        this.a = b;
        this.b = xocVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xoc xocVar = this.b;
        switch (b) {
            case 0:
                xocVar.b.setVisibility(8);
                return;
            default:
                xocVar.c.setVisibility(8);
                return;
        }
    }
}
