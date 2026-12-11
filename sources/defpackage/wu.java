package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.o;
public final class wu extends AnimatorListenerAdapter {
    public final o a;

    public wu(o oVar) {
        this.a = oVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        am.f3(new c1(this, (byte) 21));
    }
}
