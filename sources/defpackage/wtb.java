package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wtb extends AnimatorListenerAdapter {
    public final byte a;
    public final ytb b;

    public wtb(ytb ytbVar, byte b) {
        this.a = b;
        this.b = ytbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ytb ytbVar = this.b;
        switch (b) {
            case 0:
                kub kubVar = ytbVar.m0;
                kubVar.b0 = 0.0f;
                kubVar.V();
                return;
            default:
                kub kubVar2 = ytbVar.m0;
                kubVar2.a0 = 0.0f;
                kubVar2.d0 = 0.0f;
                kubVar2.V();
                return;
        }
    }
}
