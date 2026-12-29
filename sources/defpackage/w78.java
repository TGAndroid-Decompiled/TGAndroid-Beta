package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class w78 implements Runnable {
    public final byte a;
    public final a88 b;
    public final vma c;

    public w78(a88 a88Var, vma vmaVar, byte b) {
        this.a = b;
        this.b = a88Var;
        this.c = vmaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        vma vmaVar = this.c;
        a88 a88Var = this.b;
        switch (b) {
            case 0:
                a88Var.c = vmaVar;
                RectF rectF = a88Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    a88Var.h = rectF;
                }
                a88Var.c.a(rectF);
                v87 v87Var = a88Var.a;
                if (v87Var != null) {
                    v87Var.b0();
                    return;
                }
                return;
            default:
                if (vmaVar != null && a88Var.q == 0) {
                    a88Var.q = xke.b(a88Var.g);
                }
                boolean z3 = a88Var.H;
                if (vmaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (vmaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    a88Var.H = z2;
                    ValueAnimator valueAnimator = a88Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        a88Var.K = null;
                    }
                    float f2 = a88Var.I;
                    if (a88Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    a88Var.K = ofFloat;
                    ofFloat.addUpdateListener(new v78(a88Var, (byte) 0));
                    a88Var.K.addListener(new z78(a88Var, (byte) 0));
                    a88Var.K.setInterpolator(i63.h);
                    a88Var.K.start();
                    a88Var.d = vmaVar;
                    v87 v87Var2 = a88Var.a;
                    if (v87Var2 != null) {
                        v87Var2.b0();
                    }
                    if (a88Var.H) {
                        oy0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (vmaVar != a88Var.d) {
                    a88Var.d = vmaVar;
                    v87 v87Var3 = a88Var.a;
                    if (v87Var3 != null) {
                        v87Var3.b0();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
