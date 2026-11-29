package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zsb extends AnimatorListenerAdapter {
    public final stb a;

    public zsb(stb stbVar) {
        this.a = stbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        stb stbVar = this.a;
        if (stbVar.Y0 == null) {
            stbVar.L0[0].setVisibility(4);
        }
    }
}
