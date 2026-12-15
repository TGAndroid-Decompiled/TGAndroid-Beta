package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wzb extends AnimatorListenerAdapter {
    public final p0c a;

    public wzb(p0c p0cVar) {
        this.a = p0cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        p0c p0cVar = this.a;
        if (p0cVar.Y0 == null) {
            p0cVar.L0[0].setVisibility(4);
        }
    }
}
