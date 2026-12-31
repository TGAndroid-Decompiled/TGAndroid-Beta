package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
public final class zw0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cy0 b;
    public final int c;
    public final int d;

    public zw0(cy0 cy0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = cy0Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        cy0 cy0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = cy0Var.U;
                paint.setColor(en2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                cy0Var.F();
                cy0Var.f.invalidate();
                hx hxVar = cy0Var.c1;
                if (hxVar != null) {
                    if (pm.B(paint.getColor()) <= 0.721f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hxVar.b(z, false);
                    cy0Var.c1.setBackgroundColor(paint.getColor());
                }
                cy0Var.K();
                return;
            default:
                cy0Var.W = en2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                cy0Var.h();
                return;
        }
    }
}
