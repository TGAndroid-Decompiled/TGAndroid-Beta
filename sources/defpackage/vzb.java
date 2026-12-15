package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vzb extends AnimatorListenerAdapter {
    public final p0c a;

    public vzb(p0c p0cVar) {
        this.a = p0cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        char c;
        p0c p0cVar = this.a;
        s5d[] s5dVarArr = p0cVar.L0;
        if (p0cVar.Y0 != null) {
            c = 0;
        } else {
            c = 2;
        }
        s5dVarArr[c].setVisibility(4);
    }
}
