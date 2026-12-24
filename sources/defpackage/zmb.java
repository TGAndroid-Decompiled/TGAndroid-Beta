package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class zmb extends AnimatorListenerAdapter {
    public final byte a;
    public final xnb b;

    public zmb(xnb xnbVar, byte b) {
        this.a = b;
        this.b = xnbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xnb xnbVar = this.b;
        switch (b) {
            case 0:
                xnbVar.k2 = null;
                xnbVar.r.setTranslationY(0.0f);
                xnbVar.r.b(0.0f);
                return;
            case 1:
                xnbVar.n.removeView(xnbVar.N0);
                xnbVar.N0 = null;
                xnbVar.o2 = null;
                xnbVar.q2 = null;
                r46 r46Var = xnbVar.d1.M;
                boolean z = true;
                if (xnbVar.g0 == 1) {
                    z = false;
                }
                r46Var.b(z);
                return;
            default:
                hnb hnbVar = xnbVar.E2;
                if (hnbVar != null) {
                    if (hnbVar.getParent() != null) {
                        ((ViewGroup) xnbVar.E2.getParent()).removeView(xnbVar.E2);
                    }
                    xnbVar.E2 = null;
                }
                xnbVar.G2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
