package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.o;
public final class zu extends AnimatorListenerAdapter {
    public final o a;

    public zu(o oVar) {
        this.a = oVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        cm.f3(new b1(this, (byte) 21));
    }
}
