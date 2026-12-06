package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x7c extends AnimatorListenerAdapter {
    public final byte a;
    public final f8c b;

    public x7c(f8c f8cVar, byte b) {
        this.a = b;
        this.b = f8cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f8c f8cVar = this.b;
        switch (b) {
            case 0:
                if (f8cVar.b0 == animator) {
                    f8cVar.b0 = null;
                    return;
                }
                return;
            case 1:
                if (f8cVar.k0 == animator) {
                    f8cVar.k0 = null;
                }
                f8cVar.b(1.0f);
                return;
            default:
                if (f8cVar.K == animator) {
                    f8cVar.K = null;
                    return;
                }
                return;
        }
    }
}
