package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yub extends AnimatorListenerAdapter {
    public final svb a;

    public yub(svb svbVar) {
        this.a = svbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        char c;
        svb svbVar = this.a;
        v0d[] v0dVarArr = svbVar.L0;
        if (svbVar.Y0 != null) {
            c = 0;
        } else {
            c = 2;
        }
        v0dVarArr[c].setVisibility(4);
    }
}
