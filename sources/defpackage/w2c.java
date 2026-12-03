package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class w2c extends AnimatorListenerAdapter {
    public final byte a;
    public final a3c b;

    public w2c(a3c a3cVar, byte b) {
        this.a = b;
        this.b = a3cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a3c a3cVar = this.b;
        switch (b) {
            case 0:
                a3cVar.w = 0;
                a3cVar.n.setVisibility(8);
                return;
            case 1:
                a3cVar.w = 0;
                return;
            default:
                a3cVar.G.setVisibility(8);
                return;
        }
    }
}
