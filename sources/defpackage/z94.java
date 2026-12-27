package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;
public final class z94 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public z94(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.d = serializable;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        Object obj = this.d;
        int i = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ba4 ba4Var = (ba4) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < 3; i2++) {
                    float[] fArr2 = ba4Var.f;
                    float f2 = fArr[i2];
                    if (i2 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fArr2[i2] = an.V1(f2, f, floatValue);
                }
                ba4Var.a();
                return;
            case 1:
                d65 d65Var = (d65) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i);
                int i3 = iArr[0];
                if (round != i3) {
                    d65Var.q1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    return;
                }
                return;
            case 2:
                rb6 rb6Var = (rb6) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rb6Var.p1.a = gr2.f(floatValue2, ((Integer) obj).intValue(), i);
                nb6 nb6Var = rb6Var.G0;
                if (nb6Var != null) {
                    nb6Var.invalidate();
                    return;
                }
                return;
            case 3:
                sd8 sd8Var = (sd8) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sd8Var.g1.a = gr2.f(floatValue3, ((Integer) obj).intValue(), i);
                bd8 bd8Var = sd8Var.x0;
                if (bd8Var != null) {
                    bd8Var.invalidate();
                    return;
                }
                return;
            default:
                ((uza) obj2).e.F1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((bza) obj).invalidate();
                return;
        }
    }

    public z94(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
