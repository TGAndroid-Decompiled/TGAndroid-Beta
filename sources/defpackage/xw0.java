package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
public final class xw0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ay0 b;
    public final int c;
    public final int d;

    public xw0(ay0 ay0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = ay0Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        ay0 ay0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = ay0Var.R;
                paint.setColor(qo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                ay0Var.F();
                ay0Var.f.invalidate();
                uw uwVar = ay0Var.Z0;
                if (uwVar != null) {
                    if (ul.B(paint.getColor()) <= 0.721f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    uwVar.b(z, false);
                    ay0Var.Z0.setBackgroundColor(paint.getColor());
                }
                ay0Var.K();
                return;
            default:
                ay0Var.T = qo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                ay0Var.i();
                return;
        }
    }
}
