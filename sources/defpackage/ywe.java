package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class ywe extends AnimatorListenerAdapter {
    public final byte a;
    public final kxe b;

    public ywe(kxe kxeVar, byte b) {
        this.a = b;
        this.b = kxeVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        char c = 0;
        kxe kxeVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                kxeVar.C0.invalidate();
                kxeVar.B0[1].setVisibility(8);
                kxeVar.h2 = null;
                return;
            case 1:
                j4g[] j4gVarArr = kxeVar.O0;
                if (kxeVar.b1 == null) {
                    c = 2;
                }
                j4gVarArr[c].setVisibility(4);
                return;
            case 2:
                if (kxeVar.b1 == null) {
                    kxeVar.O0[0].setVisibility(4);
                    return;
                }
                return;
            case 3:
                kxeVar.G0 = null;
                return;
            case 4:
                if (kxeVar.I0.getTag() == null) {
                    kxeVar.I0.setVisibility(4);
                }
                kxeVar.M0 = null;
                return;
            case 5:
                if (kxeVar.J0.getTag() == null) {
                    kxeVar.J0.setVisibility(4);
                }
                kxeVar.N0 = null;
                return;
            case 6:
                ei1 ei1Var = kxeVar.m2;
                if (ei1Var != null) {
                    if (ei1Var.getParent() != null) {
                        ((ViewGroup) kxeVar.m2.getParent()).removeView(kxeVar.m2);
                    }
                    kxeVar.m2 = null;
                }
                kxeVar.o2 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                if (!kxeVar.u1.a()) {
                    kxeVar.W1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
