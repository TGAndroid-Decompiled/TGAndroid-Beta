package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class y3c extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final a4c c;

    public y3c(a4c a4cVar, int i, byte b) {
        this.a = b;
        this.c = a4cVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        a4c a4cVar = this.c;
        switch (b) {
            case 0:
                a4cVar.r = 0;
                a4cVar.setBackgroundColor(i);
                a4cVar.invalidate();
                return;
            default:
                a4cVar.setBackgroundColor(i);
                a4cVar.r = 0;
                a4cVar.invalidate();
                return;
        }
    }
}
