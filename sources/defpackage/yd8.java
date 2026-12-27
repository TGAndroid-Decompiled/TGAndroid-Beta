package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class yd8 implements Runnable {
    public final byte a;
    public final ce8 b;
    public final kva c;

    public yd8(ce8 ce8Var, kva kvaVar, byte b) {
        this.a = b;
        this.b = ce8Var;
        this.c = kvaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        kva kvaVar = this.c;
        ce8 ce8Var = this.b;
        switch (b) {
            case 0:
                ce8Var.c = kvaVar;
                RectF rectF = ce8Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    ce8Var.h = rectF;
                }
                ce8Var.c.a(rectF);
                c89 c89Var = ce8Var.a;
                if (c89Var != null) {
                    c89Var.n2();
                    return;
                }
                return;
            default:
                if (kvaVar != null && ce8Var.q == 0) {
                    ce8Var.q = nqd.b(ce8Var.g);
                }
                boolean z3 = ce8Var.H;
                if (kvaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (kvaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ce8Var.H = z2;
                    ValueAnimator valueAnimator = ce8Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        ce8Var.K = null;
                    }
                    float f2 = ce8Var.I;
                    if (ce8Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    ce8Var.K = ofFloat;
                    ofFloat.addUpdateListener(new xd8(ce8Var, (byte) 0));
                    ce8Var.K.addListener(new be8(ce8Var, (byte) 0));
                    ce8Var.K.setInterpolator(d93.h);
                    ce8Var.K.start();
                    ce8Var.d = kvaVar;
                    c89 c89Var2 = ce8Var.a;
                    if (c89Var2 != null) {
                        c89Var2.n2();
                    }
                    if (ce8Var.H) {
                        oz0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (kvaVar != ce8Var.d) {
                    ce8Var.d = kvaVar;
                    c89 c89Var3 = ce8Var.a;
                    if (c89Var3 != null) {
                        c89Var3.n2();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
