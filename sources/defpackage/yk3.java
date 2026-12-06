package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yk3 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final xl3 c;

    public yk3(xl3 xl3Var, float f, byte b) {
        this.a = b;
        this.c = xl3Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 81;
        int i2 = 0;
        xl3 xl3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                xl3Var.x3 = null;
                xl3Var.P = false;
                xl3Var.R = true;
                xl3Var.S = true;
                xl3Var.fragmentView.invalidate();
                if (!xl3Var.L) {
                    i = 0;
                }
                xl3Var.A3 = -(ul.M(i + 48) - f);
                xl3Var.f0[0].setTranslationY(0.0f);
                while (true) {
                    wl3[] wl3VarArr = xl3Var.f0;
                    if (i2 < wl3VarArr.length) {
                        wl3 wl3Var = wl3VarArr[i2];
                        if (wl3Var != null) {
                            wl3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        xl3Var.fragmentView.requestLayout();
                        kl3 kl3Var = xl3Var.Y;
                        if (kl3Var != null && xl3Var.b.f) {
                            kl3Var.r.requestFocus();
                            ul.G3(xl3Var.Y.r);
                            return;
                        }
                        return;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                xl3Var.x3 = null;
                xl3Var.Q = 0;
                xl3Var.P = true;
                if (!xl3Var.L) {
                    i = 0;
                }
                xl3Var.A3 = ul.M(i + 48) - f;
                xl3Var.f0[0].setTranslationY(0.0f);
                int i3 = 0;
                while (true) {
                    wl3[] wl3VarArr2 = xl3Var.f0;
                    if (i3 < wl3VarArr2.length) {
                        wl3 wl3Var2 = wl3VarArr2[i3];
                        if (wl3Var2 != null) {
                            wl3Var2.a.requestLayout();
                        }
                        i3++;
                    } else {
                        xl3Var.F0.l(false, 1.0f);
                        xl3Var.fragmentView.requestLayout();
                        return;
                    }
                }
        }
    }
}
