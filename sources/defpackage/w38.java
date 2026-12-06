package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class w38 implements Runnable {
    public final byte a;
    public final a48 b;
    public final zja c;

    public w38(a48 a48Var, zja zjaVar, byte b) {
        this.a = b;
        this.b = a48Var;
        this.c = zjaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        zja zjaVar = this.c;
        a48 a48Var = this.b;
        switch (b) {
            case 0:
                a48Var.c = zjaVar;
                RectF rectF = a48Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    a48Var.h = rectF;
                }
                a48Var.c.a(rectF);
                cp8 cp8Var = a48Var.a;
                if (cp8Var != null) {
                    cp8Var.Y();
                    return;
                }
                return;
            default:
                if (zjaVar != null && a48Var.q == 0) {
                    a48Var.q = qub.b(a48Var.g);
                }
                boolean z3 = a48Var.H;
                if (zjaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (zjaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    a48Var.H = z2;
                    ValueAnimator valueAnimator = a48Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        a48Var.K = null;
                    }
                    float f2 = a48Var.I;
                    if (a48Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    a48Var.K = ofFloat;
                    ofFloat.addUpdateListener(new v38(a48Var, (byte) 0));
                    a48Var.K.addListener(new z38(a48Var, (byte) 0));
                    a48Var.K.setInterpolator(n63.h);
                    a48Var.K.start();
                    a48Var.d = zjaVar;
                    cp8 cp8Var2 = a48Var.a;
                    if (cp8Var2 != null) {
                        cp8Var2.Y();
                    }
                    if (a48Var.H) {
                        by0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (zjaVar != a48Var.d) {
                    a48Var.d = zjaVar;
                    cp8 cp8Var3 = a48Var.a;
                    if (cp8Var3 != null) {
                        cp8Var3.Y();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
