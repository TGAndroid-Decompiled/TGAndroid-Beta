package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.s;
public final class wp1 extends AnimatorListenerAdapter {
    public final byte a;
    public final wu1 b;

    public wp1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        jr1 jr1Var;
        byte b = this.a;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.nb = 0.0f;
                wu1Var.W7();
                return;
            case 1:
                s sVar = wu1Var.u3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(false);
                    wu1Var.u3.v();
                    wu1Var.u3.setVisibility(4);
                    return;
                }
                return;
            case 2:
                wu1Var.ja = pm.M(30.0f);
                wu1Var.W7();
                return;
            case 3:
                if (wu1Var.fragmentView != null && (jr1Var = wu1Var.E0) != null) {
                    jr1Var.invalidate();
                    wu1Var.fragmentView.invalidate();
                    return;
                }
                return;
            case 4:
                wu1Var.V.setVisibility(4);
                return;
            case 5:
                if (animator.equals(wu1Var.z3)) {
                    wu1Var.z3 = null;
                    return;
                }
                return;
            case 6:
                if (animator.equals(wu1Var.z3)) {
                    wu1Var.z3 = null;
                    return;
                }
                return;
            case 7:
                if (animator.equals(wu1Var.A3)) {
                    wu1Var.B3 = 1.0f;
                    wu1Var.od();
                    wu1Var.A3 = null;
                    return;
                }
                return;
            case 8:
                if (animator.equals(wu1Var.A3)) {
                    wu1Var.B3 = 0.0f;
                    wu1Var.od();
                    wu1Var.A3 = null;
                    return;
                }
                return;
            case 9:
                wu1Var.fa = false;
                if (animator.equals(wu1Var.z3)) {
                    wu1Var.z3 = null;
                    return;
                }
                return;
            case 10:
                wu1Var.m5 = null;
                return;
            default:
                wu1Var.nb = 1.0f;
                wu1Var.e0.setVisibility(4);
                wu1Var.h1.setVisibility(4);
                wu1Var.W7();
                return;
        }
    }
}
