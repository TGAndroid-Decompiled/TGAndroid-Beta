package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vub extends AnimatorListenerAdapter {
    public final pvb a;

    public vub(pvb pvbVar) {
        this.a = pvbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        char c;
        pvb pvbVar = this.a;
        s0d[] s0dVarArr = pvbVar.L0;
        if (pvbVar.Y0 != null) {
            c = 0;
        } else {
            c = 2;
        }
        s0dVarArr[c].setVisibility(4);
    }
}
