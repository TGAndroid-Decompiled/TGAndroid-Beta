package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class x58 implements Runnable {
    public final byte a;
    public final b68 b;
    public final bma c;

    public x58(b68 b68Var, bma bmaVar, byte b) {
        this.a = b;
        this.b = b68Var;
        this.c = bmaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        bma bmaVar = this.c;
        b68 b68Var = this.b;
        switch (b) {
            case 0:
                b68Var.c = bmaVar;
                RectF rectF = b68Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    b68Var.h = rectF;
                }
                b68Var.c.a(rectF);
                iv8 iv8Var = b68Var.a;
                if (iv8Var != null) {
                    iv8Var.o2();
                    return;
                }
                return;
            default:
                if (bmaVar != null && b68Var.q == 0) {
                    b68Var.q = cxb.b(b68Var.g);
                }
                boolean z3 = b68Var.H;
                if (bmaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (bmaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    b68Var.H = z2;
                    ValueAnimator valueAnimator = b68Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        b68Var.K = null;
                    }
                    float f2 = b68Var.I;
                    if (b68Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    b68Var.K = ofFloat;
                    ofFloat.addUpdateListener(new w58(b68Var, (byte) 0));
                    b68Var.K.addListener(new a68(b68Var, (byte) 0));
                    b68Var.K.setInterpolator(f73.h);
                    b68Var.K.start();
                    b68Var.d = bmaVar;
                    iv8 iv8Var2 = b68Var.a;
                    if (iv8Var2 != null) {
                        iv8Var2.o2();
                    }
                    if (b68Var.H) {
                        gy0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (bmaVar != b68Var.d) {
                    b68Var.d = bmaVar;
                    iv8 iv8Var3 = b68Var.a;
                    if (iv8Var3 != null) {
                        iv8Var3.o2();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
