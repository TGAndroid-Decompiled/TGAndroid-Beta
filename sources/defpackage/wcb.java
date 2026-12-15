package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wcb extends AnimatorListenerAdapter {
    public final byte a;
    public final xcb b;

    public wcb(xcb xcbVar, byte b) {
        this.a = b;
        this.b = xcbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xcb xcbVar = this.b;
        switch (b) {
            case 0:
                xcbVar.s.setVisibility(8);
                return;
            case 1:
                xcbVar.s.setVisibility(8);
                return;
            default:
                xcbVar.s.setVisibility(8);
                return;
        }
    }
}
