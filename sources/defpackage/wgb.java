package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wgb extends AnimatorListenerAdapter {
    public final byte a;
    public final ygb b;

    public wgb(ygb ygbVar, byte b) {
        this.a = b;
        this.b = ygbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ygb ygbVar = this.b;
        switch (b) {
            case 0:
                khb khbVar = ygbVar.y0;
                khbVar.Y = 0.0f;
                khbVar.V();
                return;
            default:
                khb khbVar2 = ygbVar.y0;
                khbVar2.X = 0.0f;
                khbVar2.a0 = 0.0f;
                khbVar2.V();
                return;
        }
    }
}
