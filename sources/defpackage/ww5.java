package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ww5 extends AnimatorListenerAdapter {
    public final ir8 a;
    public final float b;
    public final b21 c;
    public final boolean d;
    public final gl9 e;
    public final xw5 f;

    public ww5(xw5 xw5Var, ir8 ir8Var, float f, b21 b21Var, boolean z, gl9 gl9Var) {
        this.f = xw5Var;
        this.a = ir8Var;
        this.b = f;
        this.c = b21Var;
        this.d = z;
        this.e = gl9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        ll9 ll9Var;
        xw5 xw5Var = this.f;
        xw5Var.x = null;
        rb8 rb8Var = new rb8(new ir8[]{this.a});
        ml9 ml9Var = xw5Var.a;
        rb8Var.c = ml9Var.getCurrentColor();
        rb8Var.d = this.b * 1.0f;
        b21 b21Var = this.c;
        rb8Var.e = b21Var;
        b21Var.getClass();
        if (b21Var instanceof x11) {
            currentColor = -1;
        } else {
            currentColor = ml9Var.getCurrentColor();
        }
        v78 painting = ml9Var.getPainting();
        boolean z = this.d;
        painting.c(rb8Var, currentColor, z, null);
        if (z && (ll9Var = ml9Var.a) != null) {
            ll9Var.p0();
        }
        gl9 gl9Var = this.e;
        if (gl9Var != null) {
            gl9Var.run();
        }
    }
}
