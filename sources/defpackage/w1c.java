package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class w1c extends AnimatorListenerAdapter {
    public final byte a;
    public final x1c b;

    public w1c(x1c x1cVar, byte b) {
        this.a = b;
        this.b = x1cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x1c x1cVar = this.b;
        switch (b) {
            case 0:
                x1cVar.b.s.setVisibility(8);
                return;
            default:
                x1cVar.b.a.setVisibility(8);
                return;
        }
    }
}
