package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.s;
public final class yr1 extends AnimatorListenerAdapter {
    public final byte a;
    public final rx1 b;

    public yr1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        pt1 pt1Var;
        byte b = this.a;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                rx1Var.nb = 0.0f;
                rx1Var.W7();
                return;
            case 1:
                s sVar = rx1Var.u3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(false);
                    rx1Var.u3.v();
                    rx1Var.u3.setVisibility(4);
                    return;
                }
                return;
            case 2:
                rx1Var.ja = an.M(30.0f);
                rx1Var.W7();
                return;
            case 3:
                if (rx1Var.fragmentView != null && (pt1Var = rx1Var.E0) != null) {
                    pt1Var.invalidate();
                    rx1Var.fragmentView.invalidate();
                    return;
                }
                return;
            case 4:
                rx1Var.V.setVisibility(4);
                return;
            case 5:
                if (animator.equals(rx1Var.z3)) {
                    rx1Var.z3 = null;
                    return;
                }
                return;
            case 6:
                if (animator.equals(rx1Var.z3)) {
                    rx1Var.z3 = null;
                    return;
                }
                return;
            case 7:
                if (animator.equals(rx1Var.A3)) {
                    rx1Var.B3 = 1.0f;
                    rx1Var.md();
                    rx1Var.A3 = null;
                    return;
                }
                return;
            case 8:
                if (animator.equals(rx1Var.A3)) {
                    rx1Var.B3 = 0.0f;
                    rx1Var.md();
                    rx1Var.A3 = null;
                    return;
                }
                return;
            case 9:
                rx1Var.fa = false;
                if (animator.equals(rx1Var.z3)) {
                    rx1Var.z3 = null;
                    return;
                }
                return;
            case 10:
                rx1Var.m5 = null;
                return;
            default:
                rx1Var.nb = 1.0f;
                rx1Var.e0.setVisibility(4);
                rx1Var.h1.setVisibility(4);
                rx1Var.W7();
                return;
        }
    }
}
