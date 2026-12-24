package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.o;
public final class zv extends AnimatorListenerAdapter {
    public final o a;

    public zv(o oVar) {
        this.a = oVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        cn.g3(new b1(this, (byte) 23));
    }
}
