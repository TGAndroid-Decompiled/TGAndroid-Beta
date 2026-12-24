package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
public final class yw0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final by0 b;
    public final int c;
    public final int d;

    public yw0(by0 by0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = by0Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        by0 by0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = by0Var.R;
                paint.setColor(fp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                by0Var.F();
                by0Var.f.invalidate();
                zw zwVar = by0Var.Z0;
                if (zwVar != null) {
                    if (bm.B(paint.getColor()) <= 0.721f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zwVar.b(z, false);
                    by0Var.Z0.setBackgroundColor(paint.getColor());
                }
                by0Var.K();
                return;
            default:
                by0Var.T = fp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                by0Var.i();
                return;
        }
    }
}
