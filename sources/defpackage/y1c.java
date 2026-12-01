package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class y1c extends AnimatorListenerAdapter {
    public final byte a;
    public final c2c b;

    public y1c(c2c c2cVar, byte b) {
        this.a = b;
        this.b = c2cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c2c c2cVar = this.b;
        switch (b) {
            case 0:
                c2cVar.w = 0;
                c2cVar.n.setVisibility(8);
                return;
            case 1:
                c2cVar.w = 0;
                return;
            default:
                c2cVar.G.setVisibility(8);
                return;
        }
    }
}
