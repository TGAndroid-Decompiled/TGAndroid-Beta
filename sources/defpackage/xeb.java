package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xeb extends AnimatorListenerAdapter {
    public final byte a;
    public final zeb b;

    public xeb(zeb zebVar, byte b) {
        this.a = b;
        this.b = zebVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zeb zebVar = this.b;
        switch (b) {
            case 0:
                lfb lfbVar = zebVar.y0;
                lfbVar.Y = 0.0f;
                lfbVar.V();
                return;
            default:
                lfb lfbVar2 = zebVar.y0;
                lfbVar2.X = 0.0f;
                lfbVar2.a0 = 0.0f;
                lfbVar2.V();
                return;
        }
    }
}
