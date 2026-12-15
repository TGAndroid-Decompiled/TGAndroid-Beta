package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yub extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final avb c;

    public yub(avb avbVar, int i, byte b) {
        this.a = b;
        this.c = avbVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        avb avbVar = this.c;
        switch (b) {
            case 0:
                avbVar.r = 0;
                avbVar.setBackgroundColor(i);
                avbVar.invalidate();
                return;
            default:
                avbVar.setBackgroundColor(i);
                avbVar.r = 0;
                avbVar.invalidate();
                return;
        }
    }
}
