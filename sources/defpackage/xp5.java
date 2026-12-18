package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xp5 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final yp5 c;

    public xp5(yp5 yp5Var, boolean z, byte b) {
        this.a = b;
        this.c = yp5Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        hx1 hx1Var;
        ev evVar;
        byte b = this.a;
        float f = 0.0f;
        boolean z = this.b;
        yp5 yp5Var = this.c;
        switch (b) {
            case 0:
                if (z) {
                    f = 1.0f;
                }
                yp5Var.x = f;
                yp5Var.e.setTranslationY(f * cm.M(48.0f));
                yp5Var.e.setPadding(0, 0, 0, (int) (yp5Var.x * cm.M(48.0f)));
                return;
            default:
                if (z) {
                    f = 1.0f;
                }
                yp5Var.I = f;
                yp5Var.n.setScaleX(cm.U1(0.95f, 1.0f, f));
                yp5Var.n.setScaleY(cm.U1(0.95f, 1.0f, yp5Var.I));
                kt1 kt1Var = yp5Var.f;
                if (kt1Var != null && (hx1Var = kt1Var.a) != null && (evVar = hx1Var.d4) != null) {
                    evVar.setScaleX(cm.U1(1.0f, 0.95f, yp5Var.I));
                    yp5Var.f.a.d4.setScaleY(cm.U1(1.0f, 0.95f, yp5Var.I));
                }
                yp5Var.h.setAlpha(yp5Var.I);
                if (!z) {
                    yp5Var.h.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
