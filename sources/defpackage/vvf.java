package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vvf extends AnimatorListenerAdapter {
    public final byte a;
    public final wvf b;

    public vvf(wvf wvfVar, byte b) {
        this.a = b;
        this.b = wvfVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wvf wvfVar = this.b;
        switch (b) {
            case 0:
                wvfVar.H = null;
                return;
            default:
                wvfVar.H = null;
                return;
        }
    }
}
