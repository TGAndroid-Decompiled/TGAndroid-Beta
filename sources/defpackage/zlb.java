package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zlb extends AnimatorListenerAdapter {
    public final byte a;
    public final bmb b;

    public zlb(bmb bmbVar, byte b) {
        this.a = b;
        this.b = bmbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bmb bmbVar = this.b;
        switch (b) {
            case 0:
                nmb nmbVar = bmbVar.j0;
                nmbVar.Y = 0.0f;
                nmbVar.V();
                return;
            default:
                nmb nmbVar2 = bmbVar.j0;
                nmbVar2.X = 0.0f;
                nmbVar2.a0 = 0.0f;
                nmbVar2.V();
                return;
        }
    }
}
