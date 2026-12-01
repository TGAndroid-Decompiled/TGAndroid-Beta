package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zs5 extends AnimatorListenerAdapter {
    public final ll8 a;
    public final float b;
    public final h11 c;
    public final boolean d;
    public final df9 e;
    public final at5 f;

    public zs5(at5 at5Var, ll8 ll8Var, float f, h11 h11Var, boolean z, df9 df9Var) {
        this.f = at5Var;
        this.a = ll8Var;
        this.b = f;
        this.c = h11Var;
        this.d = z;
        this.e = df9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        if9 if9Var;
        at5 at5Var = this.f;
        at5Var.x = null;
        t58 t58Var = new t58(new ll8[]{this.a});
        jf9 jf9Var = at5Var.a;
        t58Var.c = jf9Var.getCurrentColor();
        t58Var.d = this.b * 1.0f;
        h11 h11Var = this.c;
        t58Var.e = h11Var;
        h11Var.getClass();
        if (h11Var instanceof d11) {
            currentColor = -1;
        } else {
            currentColor = jf9Var.getCurrentColor();
        }
        w18 painting = jf9Var.getPainting();
        boolean z = this.d;
        painting.c(t58Var, currentColor, z, null);
        if (z && (if9Var = jf9Var.a) != null) {
            if9Var.v();
        }
        df9 df9Var = this.e;
        if (df9Var != null) {
            df9Var.run();
        }
    }
}
