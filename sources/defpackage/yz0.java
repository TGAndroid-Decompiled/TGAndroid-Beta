package defpackage;

import android.animation.ValueAnimator;
public final class yz0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;

    public yz0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ((i01) obj).s0(i2, intValue, intValue);
                return;
            case 1:
                g14 g14Var = (g14) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g14Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                g14Var.b0 = f;
                if (i2 > 0 && ((i = g14Var.O) == 2 || i == 3)) {
                    g14Var.d.setAlpha(f);
                }
                g14Var.c();
                return;
            case 2:
                zn9 zn9Var = (zn9) ((d72) obj).d;
                zn9Var.b.put(i2, (Float) valueAnimator.getAnimatedValue());
                zn9Var.d = true;
                zn9Var.a.invalidate();
                return;
            case 3:
                y8b y8bVar = (y8b) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y8bVar.n = floatValue2;
                y8bVar.setAlpha((int) ((1.0f - floatValue2) * i2));
                y8bVar.p = true;
                y8bVar.invalidateSelf();
                return;
            default:
                eg2 eg2Var = (eg2) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (eg2Var.getMessageObject() != null && eg2Var.getMessageObject().i1() == i2) {
                    eg2Var.setSelectedBackgroundProgress(floatValue3);
                    return;
                }
                return;
        }
    }
}
