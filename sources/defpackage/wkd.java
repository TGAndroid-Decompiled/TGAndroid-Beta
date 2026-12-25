package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wkd extends AnimatorListenerAdapter {
    public final byte a;
    public final xkd b;

    public wkd(xkd xkdVar, byte b) {
        this.a = b;
        this.b = xkdVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xkd xkdVar = this.b;
        switch (b) {
            case 0:
                xkdVar.H = null;
                return;
            default:
                xkdVar.H = null;
                return;
        }
    }
}
