package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class w2c extends AnimatorListenerAdapter {
    public final byte a;
    public final e3c b;

    public w2c(e3c e3cVar, byte b) {
        this.a = b;
        this.b = e3cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e3c e3cVar = this.b;
        switch (b) {
            case 0:
                if (e3cVar.b0 == animator) {
                    e3cVar.b0 = null;
                    return;
                }
                return;
            case 1:
                if (e3cVar.k0 == animator) {
                    e3cVar.k0 = null;
                }
                e3cVar.b(1.0f);
                return;
            default:
                if (e3cVar.K == animator) {
                    e3cVar.K = null;
                    return;
                }
                return;
        }
    }
}
