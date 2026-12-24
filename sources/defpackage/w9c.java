package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class w9c extends AnimatorListenerAdapter {
    public final byte a;
    public final x9c b;

    public w9c(x9c x9cVar, byte b) {
        this.a = b;
        this.b = x9cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x9c x9cVar = this.b;
        switch (b) {
            case 0:
                x9cVar.b.s.setVisibility(8);
                return;
            default:
                x9cVar.b.a.setVisibility(8);
                return;
        }
    }
}
