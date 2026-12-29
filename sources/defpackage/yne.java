package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class yne extends AnimatorListenerAdapter {
    public final byte a;
    public final ooe b;

    public yne(ooe ooeVar, byte b) {
        this.a = b;
        this.b = ooeVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        char c = 0;
        ooe ooeVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ooeVar.C0.invalidate();
                ooeVar.B0[1].setVisibility(8);
                ooeVar.h2 = null;
                return;
            case 1:
                pwf[] pwfVarArr = ooeVar.O0;
                if (ooeVar.b1 == null) {
                    c = 2;
                }
                pwfVarArr[c].setVisibility(4);
                return;
            case 2:
                if (ooeVar.b1 == null) {
                    ooeVar.O0[0].setVisibility(4);
                    return;
                }
                return;
            case 3:
                ooeVar.G0 = null;
                return;
            case 4:
                if (ooeVar.I0.getTag() == null) {
                    ooeVar.I0.setVisibility(4);
                }
                ooeVar.M0 = null;
                return;
            case 5:
                if (ooeVar.J0.getTag() == null) {
                    ooeVar.J0.setVisibility(4);
                }
                ooeVar.N0 = null;
                return;
            case 6:
                ui1 ui1Var = ooeVar.m2;
                if (ui1Var != null) {
                    if (ui1Var.getParent() != null) {
                        ((ViewGroup) ooeVar.m2.getParent()).removeView(ooeVar.m2);
                    }
                    ooeVar.m2 = null;
                }
                ooeVar.o2 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                if (!ooeVar.u1.a()) {
                    ooeVar.W1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
