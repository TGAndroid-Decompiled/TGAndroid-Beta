package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zq5 extends AnimatorListenerAdapter {
    public final xi8 a;
    public final float b;
    public final w01 c;
    public final boolean d;
    public final rc9 e;
    public final ar5 f;

    public zq5(ar5 ar5Var, xi8 xi8Var, float f, w01 w01Var, boolean z, rc9 rc9Var) {
        this.f = ar5Var;
        this.a = xi8Var;
        this.b = f;
        this.c = w01Var;
        this.d = z;
        this.e = rc9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        wc9 wc9Var;
        ar5 ar5Var = this.f;
        ar5Var.x = null;
        h38 h38Var = new h38(new xi8[]{this.a});
        xc9 xc9Var = ar5Var.a;
        h38Var.c = xc9Var.getCurrentColor();
        h38Var.d = this.b * 1.0f;
        w01 w01Var = this.c;
        h38Var.e = w01Var;
        w01Var.getClass();
        if (w01Var instanceof s01) {
            currentColor = -1;
        } else {
            currentColor = xc9Var.getCurrentColor();
        }
        kz7 painting = xc9Var.getPainting();
        boolean z = this.d;
        painting.c(h38Var, currentColor, z, null);
        if (z && (wc9Var = xc9Var.a) != null) {
            wc9Var.O();
        }
        rc9 rc9Var = this.e;
        if (rc9Var != null) {
            rc9Var.run();
        }
    }
}
