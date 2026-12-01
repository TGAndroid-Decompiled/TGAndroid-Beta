package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zub extends AnimatorListenerAdapter {
    public final svb a;

    public zub(svb svbVar) {
        this.a = svbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        svb svbVar = this.a;
        if (svbVar.Y0 == null) {
            svbVar.L0[0].setVisibility(4);
        }
    }
}
