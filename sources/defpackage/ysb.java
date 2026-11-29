package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ysb extends AnimatorListenerAdapter {
    public final stb a;

    public ysb(stb stbVar) {
        this.a = stbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        char c;
        stb stbVar = this.a;
        kyc[] kycVarArr = stbVar.L0;
        if (stbVar.Y0 != null) {
            c = 0;
        } else {
            c = 2;
        }
        kycVarArr[c].setVisibility(4);
    }
}
