package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class wkb extends AnimatorListenerAdapter {
    public final byte a;
    public final ulb b;

    public wkb(ulb ulbVar, byte b) {
        this.a = b;
        this.b = ulbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                ulbVar.k2 = null;
                ulbVar.r.setTranslationY(0.0f);
                ulbVar.r.b(0.0f);
                return;
            case 1:
                ulbVar.n.removeView(ulbVar.N0);
                ulbVar.N0 = null;
                ulbVar.o2 = null;
                ulbVar.q2 = null;
                d46 d46Var = ulbVar.d1.M;
                boolean z = true;
                if (ulbVar.g0 == 1) {
                    z = false;
                }
                d46Var.b(z);
                return;
            default:
                elb elbVar = ulbVar.E2;
                if (elbVar != null) {
                    if (elbVar.getParent() != null) {
                        ((ViewGroup) ulbVar.E2.getParent()).removeView(ulbVar.E2);
                    }
                    ulbVar.E2 = null;
                }
                ulbVar.G2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
