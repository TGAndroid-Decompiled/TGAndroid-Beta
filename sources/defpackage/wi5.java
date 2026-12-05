package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wi5 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final xi5 c;

    public wi5(xi5 xi5Var, boolean z, byte b) {
        this.a = b;
        this.c = xi5Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        iw1 iw1Var;
        su suVar;
        byte b = this.a;
        float f = 0.0f;
        boolean z = this.b;
        xi5 xi5Var = this.c;
        switch (b) {
            case 0:
                if (z) {
                    f = 1.0f;
                }
                xi5Var.x = f;
                xi5Var.e.setTranslationY(f * pl.M(48.0f));
                xi5Var.e.setPadding(0, 0, 0, (int) (xi5Var.x * pl.M(48.0f)));
                return;
            default:
                if (z) {
                    f = 1.0f;
                }
                xi5Var.F = f;
                xi5Var.n.setScaleX(pl.T1(0.95f, 1.0f, f));
                xi5Var.n.setScaleY(pl.T1(0.95f, 1.0f, xi5Var.F));
                js1 js1Var = xi5Var.f;
                if (js1Var != null && (iw1Var = js1Var.a) != null && (suVar = iw1Var.a4) != null) {
                    suVar.setScaleX(pl.T1(1.0f, 0.95f, xi5Var.F));
                    xi5Var.f.a.a4.setScaleY(pl.T1(1.0f, 0.95f, xi5Var.F));
                }
                xi5Var.h.setAlpha(xi5Var.F);
                if (!z) {
                    xi5Var.h.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
