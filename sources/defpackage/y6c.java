package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class y6c extends AnimatorListenerAdapter {
    public final byte a;
    public final c7c b;

    public y6c(c7c c7cVar, byte b) {
        this.a = b;
        this.b = c7cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c7c c7cVar = this.b;
        switch (b) {
            case 0:
                c7cVar.w = 0;
                c7cVar.n.setVisibility(8);
                return;
            case 1:
                c7cVar.w = 0;
                return;
            default:
                c7cVar.G.setVisibility(8);
                return;
        }
    }
}
