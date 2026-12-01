package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zpb extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final bqb c;

    public zpb(bqb bqbVar, int i, byte b) {
        this.a = b;
        this.c = bqbVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        bqb bqbVar = this.c;
        switch (b) {
            case 0:
                bqbVar.r = 0;
                bqbVar.setBackgroundColor(i);
                bqbVar.invalidate();
                return;
            default:
                bqbVar.setBackgroundColor(i);
                bqbVar.r = 0;
                bqbVar.invalidate();
                return;
        }
    }
}
