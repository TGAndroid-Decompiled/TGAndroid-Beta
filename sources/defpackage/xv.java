package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.o;
public final class xv extends AnimatorListenerAdapter {
    public final o a;

    public xv(o oVar) {
        this.a = oVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        an.h3(new b1(this, (byte) 23));
    }
}
