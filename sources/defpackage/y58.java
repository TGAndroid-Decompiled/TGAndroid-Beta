package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class y58 implements Runnable {
    public final byte a;
    public final c68 b;
    public final cma c;

    public y58(c68 c68Var, cma cmaVar, byte b) {
        this.a = b;
        this.b = c68Var;
        this.c = cmaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        cma cmaVar = this.c;
        c68 c68Var = this.b;
        switch (b) {
            case 0:
                c68Var.c = cmaVar;
                RectF rectF = c68Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    c68Var.h = rectF;
                }
                c68Var.c.a(rectF);
                jv8 jv8Var = c68Var.a;
                if (jv8Var != null) {
                    jv8Var.o2();
                    return;
                }
                return;
            default:
                if (cmaVar != null && c68Var.q == 0) {
                    c68Var.q = exb.b(c68Var.g);
                }
                boolean z3 = c68Var.H;
                if (cmaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (cmaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c68Var.H = z2;
                    ValueAnimator valueAnimator = c68Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        c68Var.K = null;
                    }
                    float f2 = c68Var.I;
                    if (c68Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    c68Var.K = ofFloat;
                    ofFloat.addUpdateListener(new x58(c68Var, (byte) 0));
                    c68Var.K.addListener(new b68(c68Var, (byte) 0));
                    c68Var.K.setInterpolator(f73.h);
                    c68Var.K.start();
                    c68Var.d = cmaVar;
                    jv8 jv8Var2 = c68Var.a;
                    if (jv8Var2 != null) {
                        jv8Var2.o2();
                    }
                    if (c68Var.H) {
                        gy0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (cmaVar != c68Var.d) {
                    c68Var.d = cmaVar;
                    jv8 jv8Var3 = c68Var.a;
                    if (jv8Var3 != null) {
                        jv8Var3.o2();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
