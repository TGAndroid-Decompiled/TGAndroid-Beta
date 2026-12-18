package defpackage;

import android.animation.ValueAnimator;
public final class zy0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;

    public zy0(Object obj, int i, byte b) {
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
                ((jz0) obj).r0(i2, intValue, intValue);
                return;
            case 1:
                yz3 yz3Var = (yz3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yz3Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                yz3Var.b0 = f;
                if (i2 > 0 && ((i = yz3Var.O) == 2 || i == 3)) {
                    yz3Var.d.setAlpha(f);
                }
                yz3Var.c();
                return;
            case 2:
                fm9 fm9Var = (fm9) ((g62) obj).d;
                fm9Var.b.put(i2, (Float) valueAnimator.getAnimatedValue());
                fm9Var.d = true;
                fm9Var.a.invalidate();
                return;
            case 3:
                b7b b7bVar = (b7b) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b7bVar.n = floatValue2;
                b7bVar.setAlpha((int) ((1.0f - floatValue2) * i2));
                b7bVar.p = true;
                b7bVar.invalidateSelf();
                return;
            default:
                bf2 bf2Var = (bf2) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (bf2Var.getMessageObject() != null && bf2Var.getMessageObject().f1() == i2) {
                    bf2Var.setSelectedBackgroundProgress(floatValue3);
                    return;
                }
                return;
        }
    }
}
