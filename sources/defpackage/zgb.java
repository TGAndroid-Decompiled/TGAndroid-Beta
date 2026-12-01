package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zgb extends AnimatorListenerAdapter {
    public final byte a;
    public final bhb b;

    public zgb(bhb bhbVar, byte b) {
        this.a = b;
        this.b = bhbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bhb bhbVar = this.b;
        switch (b) {
            case 0:
                nhb nhbVar = bhbVar.y0;
                nhbVar.Y = 0.0f;
                nhbVar.V();
                return;
            default:
                nhb nhbVar2 = bhbVar.y0;
                nhbVar2.X = 0.0f;
                nhbVar2.a0 = 0.0f;
                nhbVar2.V();
                return;
        }
    }
}
