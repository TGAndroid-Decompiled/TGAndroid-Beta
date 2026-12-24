package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wn extends AnimatorListenerAdapter {
    public final byte a;
    public final co b;

    public wn(co coVar, byte b) {
        this.a = b;
        this.b = coVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        co coVar = this.b;
        switch (b) {
            case 0:
                co.e(coVar);
                co.f();
                return;
            case 1:
                co.e(coVar);
                if (co.a(coVar) != null) {
                    co.a(coVar).run();
                    co.d(coVar);
                    return;
                }
                return;
            default:
                co.b(coVar);
                return;
        }
    }
}
