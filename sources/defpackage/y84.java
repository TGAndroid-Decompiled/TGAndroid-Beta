package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;
public final class y84 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public y84(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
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
                a94 a94Var = (a94) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < 3; i2++) {
                    float[] fArr2 = a94Var.f;
                    float f2 = fArr[i2];
                    if (i2 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fArr2[i2] = cm.U1(f2, f, floatValue);
                }
                a94Var.a();
                return;
            case 1:
                c55 c55Var = (c55) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i);
                int i3 = iArr[0];
                if (round != i3) {
                    c55Var.t1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    return;
                }
                return;
            case 2:
                ra6 ra6Var = (ra6) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ra6Var.o1.a = lq2.f(floatValue2, ((Integer) obj).intValue(), i);
                na6 na6Var = ra6Var.G0;
                if (na6Var != null) {
                    na6Var.invalidate();
                    return;
                }
                return;
            case 3:
                ic8 ic8Var = (ic8) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ic8Var.e1.a = lq2.f(floatValue3, ((Integer) obj).intValue(), i);
                ec8 ec8Var = ic8Var.x0;
                if (ec8Var != null) {
                    ec8Var.invalidate();
                    return;
                }
                return;
            default:
                ((lya) obj2).e.D1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((txa) obj).invalidate();
                return;
        }
    }

    public y84(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
