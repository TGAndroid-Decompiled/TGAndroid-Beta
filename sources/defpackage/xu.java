package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.o;
public final class xu extends AnimatorListenerAdapter {
    public final o a;

    public xu(o oVar) {
        this.a = oVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        bm.f3(new c1(this, (byte) 21));
    }
}
