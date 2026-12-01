package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xpb extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final zpb c;

    public xpb(zpb zpbVar, int i, byte b) {
        this.a = b;
        this.c = zpbVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        zpb zpbVar = this.c;
        switch (b) {
            case 0:
                zpbVar.r = 0;
                zpbVar.setBackgroundColor(i);
                zpbVar.invalidate();
                return;
            default:
                zpbVar.setBackgroundColor(i);
                zpbVar.r = 0;
                zpbVar.invalidate();
                return;
        }
    }
}
