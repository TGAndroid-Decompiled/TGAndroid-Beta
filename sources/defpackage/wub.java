package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wub extends AnimatorListenerAdapter {
    public final pvb a;

    public wub(pvb pvbVar) {
        this.a = pvbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        pvb pvbVar = this.a;
        if (pvbVar.Y0 == null) {
            pvbVar.L0[0].setVisibility(4);
        }
    }
}
