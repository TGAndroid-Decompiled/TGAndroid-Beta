package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class wfb extends AnimatorListenerAdapter {
    public final byte a;
    public final ugb b;

    public wfb(ugb ugbVar, byte b) {
        this.a = b;
        this.b = ugbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ugb ugbVar = this.b;
        switch (b) {
            case 0:
                ugbVar.k2 = null;
                ugbVar.r.setTranslationY(0.0f);
                ugbVar.r.b(0.0f);
                return;
            case 1:
                ugbVar.n.removeView(ugbVar.N0);
                ugbVar.N0 = null;
                ugbVar.o2 = null;
                ugbVar.q2 = null;
                t06 t06Var = ugbVar.d1.M;
                boolean z = true;
                if (ugbVar.g0 == 1) {
                    z = false;
                }
                t06Var.b(z);
                return;
            default:
                egb egbVar = ugbVar.E2;
                if (egbVar != null) {
                    if (egbVar.getParent() != null) {
                        ((ViewGroup) ugbVar.E2.getParent()).removeView(ugbVar.E2);
                    }
                    ugbVar.E2 = null;
                }
                ugbVar.G2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
