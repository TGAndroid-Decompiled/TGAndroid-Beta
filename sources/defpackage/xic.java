package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xic extends AnimatorListenerAdapter {
    public final byte a;
    public final fjc b;

    public xic(fjc fjcVar, byte b) {
        this.a = b;
        this.b = fjcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fjc fjcVar = this.b;
        switch (b) {
            case 0:
                if (fjcVar.e0 == animator) {
                    fjcVar.e0 = null;
                    return;
                }
                return;
            case 1:
                if (fjcVar.n0 == animator) {
                    fjcVar.n0 = null;
                }
                fjcVar.b(1.0f);
                return;
            default:
                if (fjcVar.N == animator) {
                    fjcVar.N = null;
                    return;
                }
                return;
        }
    }
}
