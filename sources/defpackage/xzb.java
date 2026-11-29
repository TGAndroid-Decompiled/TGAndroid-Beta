package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xzb extends AnimatorListenerAdapter {
    public final byte a;
    public final b0c b;

    public xzb(b0c b0cVar, byte b) {
        this.a = b;
        this.b = b0cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b0c b0cVar = this.b;
        switch (b) {
            case 0:
                b0cVar.w = 0;
                b0cVar.n.setVisibility(8);
                return;
            case 1:
                b0cVar.w = 0;
                return;
            default:
                b0cVar.G.setVisibility(8);
                return;
        }
    }
}
