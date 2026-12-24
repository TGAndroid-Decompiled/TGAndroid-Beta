package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xvb extends AnimatorListenerAdapter {
    public final byte a;
    public final zvb b;

    public xvb(zvb zvbVar, byte b) {
        this.a = b;
        this.b = zvbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zvb zvbVar = this.b;
        switch (b) {
            case 0:
                lwb lwbVar = zvbVar.m0;
                lwbVar.b0 = 0.0f;
                lwbVar.V();
                return;
            default:
                lwb lwbVar2 = zvbVar.m0;
                lwbVar2.a0 = 0.0f;
                lwbVar2.d0 = 0.0f;
                lwbVar2.V();
                return;
        }
    }
}
