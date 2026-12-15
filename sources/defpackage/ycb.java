package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ycb extends AnimatorListenerAdapter {
    public final byte a;
    public final zcb b;

    public ycb(zcb zcbVar, byte b) {
        this.a = b;
        this.b = zcbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zcb zcbVar = this.b;
        switch (b) {
            case 0:
                zcbVar.s.setVisibility(8);
                return;
            case 1:
                zcbVar.s.setVisibility(8);
                return;
            default:
                zcbVar.s.setVisibility(8);
                return;
        }
    }
}
