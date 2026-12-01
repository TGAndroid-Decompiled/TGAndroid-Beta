package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zs5 extends AnimatorListenerAdapter {
    public final hl8 a;
    public final float b;
    public final h11 c;
    public final boolean d;
    public final ze9 e;
    public final at5 f;

    public zs5(at5 at5Var, hl8 hl8Var, float f, h11 h11Var, boolean z, ze9 ze9Var) {
        this.f = at5Var;
        this.a = hl8Var;
        this.b = f;
        this.c = h11Var;
        this.d = z;
        this.e = ze9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        ef9 ef9Var;
        at5 at5Var = this.f;
        at5Var.x = null;
        p58 p58Var = new p58(new hl8[]{this.a});
        ff9 ff9Var = at5Var.a;
        p58Var.c = ff9Var.getCurrentColor();
        p58Var.d = this.b * 1.0f;
        h11 h11Var = this.c;
        p58Var.e = h11Var;
        h11Var.getClass();
        if (h11Var instanceof d11) {
            currentColor = -1;
        } else {
            currentColor = ff9Var.getCurrentColor();
        }
        s18 painting = ff9Var.getPainting();
        boolean z = this.d;
        painting.c(p58Var, currentColor, z, null);
        if (z && (ef9Var = ff9Var.a) != null) {
            ef9Var.v();
        }
        ze9 ze9Var = this.e;
        if (ze9Var != null) {
            ze9Var.run();
        }
    }
}
