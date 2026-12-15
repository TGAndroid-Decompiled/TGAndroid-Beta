package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class w6c extends AnimatorListenerAdapter {
    public final byte a;
    public final x6c b;

    public w6c(x6c x6cVar, byte b) {
        this.a = b;
        this.b = x6cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x6c x6cVar = this.b;
        switch (b) {
            case 0:
                x6cVar.b.s.setVisibility(8);
                return;
            default:
                x6cVar.b.a.setVisibility(8);
                return;
        }
    }
}
