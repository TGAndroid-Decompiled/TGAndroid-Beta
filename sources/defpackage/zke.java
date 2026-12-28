package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class zke extends AnimatorListenerAdapter {
    public final byte a;
    public final ple b;

    public zke(ple pleVar, byte b) {
        this.a = b;
        this.b = pleVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        char c = 0;
        ple pleVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                pleVar.C0.invalidate();
                pleVar.B0[1].setVisibility(8);
                pleVar.h2 = null;
                return;
            case 1:
                vsf[] vsfVarArr = pleVar.O0;
                if (pleVar.b1 == null) {
                    c = 2;
                }
                vsfVarArr[c].setVisibility(4);
                return;
            case 2:
                if (pleVar.b1 == null) {
                    pleVar.O0[0].setVisibility(4);
                    return;
                }
                return;
            case 3:
                pleVar.G0 = null;
                return;
            case 4:
                if (pleVar.I0.getTag() == null) {
                    pleVar.I0.setVisibility(4);
                }
                pleVar.M0 = null;
                return;
            case 5:
                if (pleVar.J0.getTag() == null) {
                    pleVar.J0.setVisibility(4);
                }
                pleVar.N0 = null;
                return;
            case 6:
                ti1 ti1Var = pleVar.m2;
                if (ti1Var != null) {
                    if (ti1Var.getParent() != null) {
                        ((ViewGroup) pleVar.m2.getParent()).removeView(pleVar.m2);
                    }
                    pleVar.m2 = null;
                }
                pleVar.o2 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                if (!pleVar.u1.a()) {
                    pleVar.W1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
