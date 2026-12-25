package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class wtb extends AnimatorListenerAdapter {
    public final byte a;
    public final uub b;

    public wtb(uub uubVar, byte b) {
        this.a = b;
        this.b = uubVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uub uubVar = this.b;
        switch (b) {
            case 0:
                uubVar.n2 = null;
                uubVar.r.setTranslationY(0.0f);
                uubVar.r.b(0.0f);
                return;
            case 1:
                uubVar.n.removeView(uubVar.Q0);
                uubVar.Q0 = null;
                uubVar.r2 = null;
                uubVar.t2 = null;
                pa6 pa6Var = uubVar.g1.P;
                boolean z = true;
                if (uubVar.j0 == 1) {
                    z = false;
                }
                pa6Var.b(z);
                return;
            default:
                eub eubVar = uubVar.H2;
                if (eubVar != null) {
                    if (eubVar.getParent() != null) {
                        ((ViewGroup) uubVar.H2.getParent()).removeView(uubVar.H2);
                    }
                    uubVar.H2 = null;
                }
                uubVar.J2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
