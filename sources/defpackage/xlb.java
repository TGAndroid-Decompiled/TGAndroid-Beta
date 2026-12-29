package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xlb extends AnimatorListenerAdapter {
    public final byte a;
    public final zlb b;

    public xlb(zlb zlbVar, byte b) {
        this.a = b;
        this.b = zlbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zlb zlbVar = this.b;
        switch (b) {
            case 0:
                lmb lmbVar = zlbVar.m0;
                lmbVar.b0 = 0.0f;
                lmbVar.V();
                return;
            default:
                lmb lmbVar2 = zlbVar.m0;
                lmbVar2.a0 = 0.0f;
                lmbVar2.d0 = 0.0f;
                lmbVar2.V();
                return;
        }
    }
}
