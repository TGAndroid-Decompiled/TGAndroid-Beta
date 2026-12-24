package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yzc extends AnimatorListenerAdapter {
    public final byte a;
    public final zzc b;

    public yzc(zzc zzcVar, byte b) {
        this.a = b;
        this.b = zzcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zzc zzcVar = this.b;
        switch (b) {
            case 0:
                zzcVar.b.setVisibility(8);
                return;
            default:
                zzcVar.c.setVisibility(8);
                return;
        }
    }
}
